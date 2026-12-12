package dev.rinchan.killconfirmed;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;

/** Sound lookup bridge for Minecraft 26.1.2 through 26.3. */
final class VersionedSounds {
    private VersionedSounds() {}

    static SoundEvent chainStep() {
        return SoundEvents.CHAIN_STEP;
    }
}
