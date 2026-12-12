package dev.rinchan.killconfirmed;

import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;

/** Slot constructor bridge for Minecraft 26.1.2 through 26.3. */
abstract class VersionedSlot extends Slot {
    enum SlotKind {
        CONTAINER,
        INVENTORY,
        HOTBAR
    }

    protected VersionedSlot(Container container, int slot, int x, int y, SlotKind kind) {
        super(container, slot, x, y);
    }
}
