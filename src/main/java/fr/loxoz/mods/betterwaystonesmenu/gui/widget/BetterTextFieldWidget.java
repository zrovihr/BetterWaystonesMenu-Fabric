package fr.loxoz.mods.betterwaystonesmenu.gui.widget;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.network.chat.Component;

public class BetterTextFieldWidget extends EditBox {
    public BetterTextFieldWidget(Font textRenderer, int x, int y, int width, int height, Component message) {
        super(textRenderer, x, y, width, height, message);
    }

    public void tick() {
        // EditBox doesn't have tick() in 1.21.1, it's usually handled by the screen
    }

    @Override
    public void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        if (!this.isVisible()) {
            return;
        }
        super.renderWidget(graphics, mouseX, mouseY, partialTick);
    }

    public int _getX() { return getX(); }
    public int _getY() { return getY(); }

    @Override
    public void setPosition(int x, int y) {
        super.setPosition(x, y);
    }
}
