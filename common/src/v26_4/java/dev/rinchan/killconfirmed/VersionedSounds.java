package dev.rinchan.killconfirmed;

import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;

/** Sound lookup bridge for Minecraft 26.4+. */
final class VersionedSounds {
    private VersionedSounds() {}

    static SoundEvent chainStep() {
        return SoundEvents.CHAIN.stepSound()
                .map(Holder::value)
                .orElseGet(SoundEvents.ARMOR_EQUIP_CHAIN::value);
    }
}
