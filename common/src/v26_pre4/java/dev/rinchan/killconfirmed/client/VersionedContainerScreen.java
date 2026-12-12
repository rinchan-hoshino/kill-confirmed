package dev.rinchan.killconfirmed.client;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;

/** Container screen render-state bridge for Minecraft 26.1.2 through 26.3. */
abstract class VersionedContainerScreen<T extends AbstractContainerMenu> extends AbstractContainerScreen<T> {
    protected VersionedContainerScreen(T menu, Inventory playerInventory, Component title, int imageWidth, int imageHeight) {
        super(menu, playerInventory, title, imageWidth, imageHeight);
    }

    protected abstract void renderCaseBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY);

    protected abstract void renderCaseOverlay(GuiGraphicsExtractor graphics, int mouseX, int mouseY);

    protected void renderVanillaSlotTooltip(GuiGraphicsExtractor graphics, int mouseX, int mouseY) {
        this.extractTooltip(graphics, mouseX, mouseY);
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        renderCaseBackground(graphics, mouseX, mouseY);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(graphics, mouseX, mouseY, partialTick);
        renderCaseOverlay(graphics, mouseX, mouseY);
    }
}
