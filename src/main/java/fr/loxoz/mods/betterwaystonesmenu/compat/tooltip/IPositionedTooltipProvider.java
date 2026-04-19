package fr.loxoz.mods.betterwaystonesmenu.compat.tooltip;

import net.minecraft.client.gui.components.AbstractWidget;

public interface IPositionedTooltipProvider extends ITooltipProvider {
    boolean shouldShowTooltip();

    default TooltipPos getTooltipPos(int mouseX, int mouseY) {
        if (this instanceof AbstractWidget widget) {
            return getFromWidget(widget, getTooltipOffset());
        }
        return new TooltipPos(mouseX, mouseY);
    }

    default TooltipOffset getTooltipOffset() {
        return TooltipOffset.ZERO;
    }

    static TooltipPos getFromWidget(AbstractWidget widget, TooltipOffset offset) {
        return new TooltipPos(widget.getX() + offset.x(), widget.getY() + offset.y());
    }
}
