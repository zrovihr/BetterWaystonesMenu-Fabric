package fr.loxoz.mods.betterwaystonesmenu.compat.widget;

import fr.loxoz.mods.betterwaystonesmenu.compat.tooltip.IPositionedTooltipProvider;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class TexturedButtonTooltipWidget extends Button implements IPositionedTooltipProvider {
    private final int u;
    private final int v;
    private final int hoverVOffset;
    private final ResourceLocation texture;
    private final int textureWidth;
    private final int textureHeight;

    public TexturedButtonTooltipWidget(int x, int y, int width, int height, int u, int v, int hoverVOffset, ResourceLocation texture, int textureWidth, int textureHeight, Button.OnPress onClick, Component message) {
        super(x, y, width, height, message, onClick, DEFAULT_NARRATION);
        this.u = u;
        this.v = v;
        this.hoverVOffset = hoverVOffset;
        this.texture = texture;
        this.textureWidth = textureWidth;
        this.textureHeight = textureHeight;
    }

    @Override
    protected void renderWidget(@NotNull GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        int vOffset = isHoveredOrFocused() ? hoverVOffset : 0;
        graphics.blit(texture, getX(), getY(), (float) u, (float) (v + vOffset), getWidth(), getHeight(), textureWidth, textureHeight);
    }

    @Override
    public boolean shouldShowTooltip() {
        return isHoveredOrFocused();
    }

    @Override
    public List<Component> getTooltipComponents() {
        return List.of(getMessage());
    }
}
