#!/usr/bin/env python3
"""Build all supported loader/version targets from profiles.json and verify zero-RinLib JARs."""
import argparse
import fcntl
import hashlib
import json
import os
from pathlib import Path
import shutil
import subprocess
import zipfile

ROOT = Path(__file__).resolve().parents[1]
MAX_JAR_BYTES = 256 * 1024


def discover_jdk(major: int) -> str:
    env_key = f"JAVA_{major}_HOME"
    if env_key in os.environ and Path(os.environ[env_key]).is_dir():
        return os.environ[env_key]
    candidates = [
        Path(f"/opt/homebrew/opt/openjdk@{major}/libexec/openjdk.jdk/Contents/Home"),
        Path(f"/Users/rin/Library/Java/JavaVirtualMachines/temurin-{major}.jdk/Contents/Home"),
    ]
    for pattern in (
        f"/opt/homebrew/Cellar/openjdk@{major}/*/libexec/openjdk.jdk/Contents/Home",
        f"{Path.home()}/.gradle/jdks/*-{major}-*/Contents/Home",
    ):
        for p in sorted(Path("/").glob(pattern.lstrip("/")), reverse=True):
            candidates.append(p)
    for c in candidates:
        if (c / "bin/java").is_file():
            return str(c)
    raise RuntimeError(f"Could not find JDK {major}; set {env_key}")


def verify_jar(jar_path: Path, minecraft: str, loader: str):
    size = jar_path.stat().st_size
    if size >= MAX_JAR_BYTES:
        raise RuntimeError(f"JAR exceeds budget ({MAX_JAR_BYTES}B): {jar_path.name} ({size} bytes)")
    with zipfile.ZipFile(jar_path) as zf:
        names = set(zf.namelist())
        for name in names:
            if "rinlib" in name.lower():
                raise RuntimeError(f"Forbidden rinlib entry found in {jar_path.name}: {name}")
            if "LootContainerMixin" in name:
                raise RuntimeError(f"Forbidden legacy LootContainerMixin entry found in {jar_path.name}: {name}")
        if loader == "neoforge":
            required = {
                "dev/rinchan/killconfirmed/neoforge/DogTagCaseLootModifier.class",
                "data/kill_confirmed/loot_modifiers/dog_tag_case_chest_loot.json",
            }
            if minecraft == "1.21.1":
                required.add("data/neoforge/loot_modifiers/global_loot_modifiers.json")
            elif "data/neoforge/loot_modifiers/global_loot_modifiers.json" in names:
                raise RuntimeError(
                    f"Unexpected legacy global_loot_modifiers.json in NeoForge {minecraft}: {jar_path.name}"
                )
            missing = sorted(required - names)
            if missing:
                raise RuntimeError(f"Missing NeoForge GLM entries in {jar_path.name}: {missing}")
        elif loader == "forge":
            required = {
                "dev/rinchan/killconfirmed/forge/DogTagCaseLootModifier.class",
                "data/forge/loot_modifiers/global_loot_modifiers.json",
                "data/kill_confirmed/loot_modifiers/dog_tag_case_chest_loot.json",
            }
            missing = sorted(required - names)
            if missing:
                raise RuntimeError(f"Missing Forge GLM entries in {jar_path.name}: {missing}")
        elif loader == "fabric":
            required = {
                "dev/rinchan/killconfirmed/fabric/mixin/LootTableMixin.class",
                "kill_confirmed.fabric.loot.mixins.json",
            }
            missing = sorted(required - names)
            if missing:
                raise RuntimeError(f"Missing Fabric loot hook entries in {jar_path.name}: {missing}")
        if minecraft == "1.20.1" and loader == "forge":
            if "pack.mcmeta" not in names:
                raise RuntimeError(f"Missing pack.mcmeta in {jar_path.name}")
            pack_meta = json.loads(zf.read("pack.mcmeta").decode("utf-8"))
            pack_format = pack_meta.get("pack", {}).get("pack_format")
            if pack_format != 15:
                raise RuntimeError(
                    f"Expected pack.pack_format == 15 in {jar_path.name}, got {pack_format!r}"
                )
        elif "pack.mcmeta" in names:
            pack_meta = json.loads(zf.read("pack.mcmeta").decode("utf-8"))
            if pack_meta.get("pack", {}).get("pack_format") == 15:
                raise RuntimeError(
                    f"Unexpected pack_format == 15 pack.mcmeta in {jar_path.name}"
                )

        refmaps = sorted(n for n in names if n.endswith(".refmap.json"))
        mixin_jsons = sorted(n for n in names if n.endswith(".mixins.json"))
        for mixin_json in mixin_jsons:
            mixin_cfg = json.loads(zf.read(mixin_json).decode("utf-8"))
            declared_refmap = mixin_cfg.get("refmap")
            if refmaps:
                if not declared_refmap or declared_refmap not in refmaps:
                    raise RuntimeError(
                        f"{jar_path.name} contains refmap(s) {refmaps} but {mixin_json} "
                        f"declares refmap={declared_refmap!r}"
                    )
            elif declared_refmap:
                raise RuntimeError(
                    f"{jar_path.name} has no *.refmap.json but {mixin_json} "
                    f"declares dangling refmap={declared_refmap!r}"
                )


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("--profile", help="Optional single MC version to build")
    parser.add_argument("--loader", help="Optional single loader to build")
    args = parser.parse_args()

    profiles = json.loads((ROOT / "profiles.json").read_text())
    version = next(
        line.split("=", 1)[1].strip()
        for line in (ROOT / "gradle.properties").read_text().splitlines()
        if line.startswith("mod_version=")
    )
    output = ROOT / "build/releases"
    if not args.profile and not args.loader and output.exists():
        shutil.rmtree(output)
    output.mkdir(parents=True, exist_ok=True)
    lock = (ROOT / "build/matrix.lock").open("w")
    fcntl.flock(lock, fcntl.LOCK_EX)

    all_jdks = {major: discover_jdk(major) for major in sorted({p["java"] for p in profiles.values()})}
    installations_paths = ",".join(all_jdks.values())

    manifest = []
    for minecraft, profile in profiles.items():
        if args.profile and minecraft != args.profile:
            continue
        loaders = [l for l in profile["loaders"] if not args.loader or l == args.loader]
        if not loaders:
            continue
        env = os.environ.copy()
        # fabric-loom 1.20+ requires Gradle itself to run on Java 25+, while Java 17/21 are used via toolchain.
        daemon_java = all_jdks.get(25) or all_jdks[profile["java"]]
        env["JAVA_HOME"] = daemon_java

        tasks = [f":{loader}:clean" for loader in loaders] + [f":{loader}:build" for loader in loaders]
        command = [
            str(ROOT / "gradlew"),
            *tasks,
            "-Pminecraft_version=" + minecraft,
            "-Ploader=all",
            "-Porg.gradle.java.installations.paths=" + installations_paths,
            "--no-configuration-cache",
            "--max-workers=2",
        ]
        subprocess.run(command, cwd=ROOT, env=env, check=True)

        for loader in loaders:
            source = (
                ROOT
                / f"build/profiles/{minecraft}/{loader}/libs/kill_confirmed-{loader}-{version}+{minecraft}.jar"
            )
            target = output / f"kill-confirmed-{version}+{minecraft}-{loader}.jar"
            shutil.copy2(source, target)
            verify_jar(target, minecraft, loader)
            binary = target.read_bytes()
            manifest.append(
                dict(
                    minecraft=minecraft,
                    loader=loader,
                    file=str(target),
                    bytes=len(binary),
                    sha256=hashlib.sha256(binary).hexdigest(),
                    sha512=hashlib.sha512(binary).hexdigest(),
                )
            )
            print(f"BUILT {minecraft} {loader}: {target.name} ({len(binary):,} bytes)", flush=True)

    (output / "manifest.json").write_text(json.dumps(manifest, indent=2) + "\n")
    print(f"ALL DONE ({len(manifest)} targets).", flush=True)


if __name__ == "__main__":
    main()
