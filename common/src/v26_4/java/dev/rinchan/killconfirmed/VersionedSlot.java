package dev.rinchan.killconfirmed;

import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;

/** Slot constructor bridge for Minecraft 26.4+. */
abstract class VersionedSlot extends Slot {
    enum SlotKind {
        CONTAINER,
        INVENTORY,
        HOTBAR
    }

    protected VersionedSlot(Container container, int slot, int x, int y, SlotKind kind) {
        super(container, slot, x, y, toSection(kind));
    }

    private static Slot.Section toSection(SlotKind kind) {
        return switch (kind) {
            case CONTAINER -> Slot.Section.CONTAINER;
            case INVENTORY -> Slot.Section.INVENTORY;
            case HOTBAR -> Slot.Section.HOTBAR;
        };
    }
}
