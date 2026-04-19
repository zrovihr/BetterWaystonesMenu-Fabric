package fr.loxoz.mods.betterwaystonesmenu.gui.widget;

import com.google.common.collect.Lists;
import fr.loxoz.mods.betterwaystonesmenu.compat.tooltip.IPositionedTooltipProvider;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class BetterRemoveWaystoneButton extends Button implements IPositionedTooltipProvider {
    private static final ResourceLocation BEACON_GUI_TEXTURE = ResourceLocation.withDefaultNamespace("textures/gui/container/beacon.png");
    public final boolean global;
    private boolean clickable = false;

    public BetterRemoveWaystoneButton(int x, int y, int width, int height, boolean global, OnPress onPress) {
        super(x, y, width, height, Component.empty(), onPress, DEFAULT_NARRATION);
        this.global = global;
    }

    @Override
    protected void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        clickable = Screen.hasShiftDown() && isHoveredOrFocused();
        super.renderWidget(graphics, mouseX, mouseY, partialTick);

        int color_over = clickable ? 0x33dc2626 : 0x99262626;
        int pad = clickable ? 1 : 0;
        graphics.fill(getX() + pad, getY() + pad, getX() + width - pad, getY() + height - pad, color_over);
        float color = clickable ? 1f : 0.5f;
        int icon_w = 13;
        graphics.setColor(color, color, color, color);
        graphics.blit(BEACON_GUI_TEXTURE, getX() + (width - icon_w) / 2, getY() + (height - icon_w) / 2, 114, 223, icon_w, icon_w);
        graphics.setColor(1f, 1f, 1f, 1f);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (!clickable) return false;
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public void onPress() {
        if (!clickable) return;
        super.onPress();
    }

    @Override
    public void playDownSound(@NotNull SoundManager soundManager) {
        if (!clickable) return;
        super.playDownSound(soundManager);
    }

    @Override
    public @NotNull Component getMessage() {
        if (clickable) return Component.translatable("gui.waystones.waystone_selection.click_to_delete");
        return Component.translatable("gui.waystones.waystone_selection.hold_shift_to_delete");
    }

    @Override
    public boolean shouldShowTooltip() {
        return visible && isHoveredOrFocused();
    }

    @Override
    public List<Component> getTooltipComponents() {
        List<Component> tooltip = Lists.newArrayList(getMessage());
        if (global) tooltip.add(Component.translatable("gui.waystones.waystone_selection.deleting_global_for_all"));
        return tooltip;
    }
}
