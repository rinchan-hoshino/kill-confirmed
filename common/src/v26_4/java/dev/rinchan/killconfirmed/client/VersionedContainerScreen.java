package dev.rinchan.killconfirmed.client;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;

/** Container screen render-state bridge for Minecraft 26.4+. */
abstract class VersionedContainerScreen<T extends AbstractContainerMenu> extends AbstractContainerScreen<T> {
    protected VersionedContainerScreen(T menu, Inventory playerInventory, Component title, int imageWidth, int imageHeight) {
        super(menu, playerInventory, title, imageWidth, imageHeight);
    }

    protected abstract void renderCaseBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY);

    protected abstract void renderCaseOverlay(GuiGraphicsExtractor graphics, int mouseX, int mouseY);

    protected void renderVanillaSlotTooltip(GuiGraphicsExtractor graphics, int mouseX, int mouseY) {
        // SlotWidget handles hovered slot tooltips in Minecraft 26.4+.
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics) {
        renderCaseBackground(graphics, graphics.mouseX(), graphics.mouseY());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        super.extractRenderState(graphics);
        renderCaseOverlay(graphics, graphics.mouseX(), graphics.mouseY());
    }
}
