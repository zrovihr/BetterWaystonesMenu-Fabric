package fr.loxoz.mods.betterwaystonesmenu.compat.tooltip;

import net.minecraft.network.chat.Component;

import java.util.List;
import java.util.function.Supplier;

public class PositionedTooltip implements IPositionedTooltipProvider {
    private final ITooltipProvider target;
    private final Supplier<TooltipOffset> offset;

    public PositionedTooltip(ITooltipProvider target, Supplier<TooltipOffset> offset) {
        this.target = target;
        this.offset = offset;
    }

    public ITooltipProvider getTarget() { return target; }

    @Override
    public boolean shouldShowTooltip() {
        return target.shouldShowTooltip();
    }

    @Override
    public List<Component> getTooltipComponents() {
        return target.getTooltipComponents();
    }

    @Override
    public TooltipPos getTooltipPos(int mouseX, int mouseY) {
        TooltipOffset off = offset.get();
        if (target instanceof IPositionedTooltipProvider positioned) {
            TooltipPos pos = positioned.getTooltipPos(mouseX, mouseY);
            return new TooltipPos(pos.x() + off.x(), pos.y() + off.y());
        }
        return new TooltipPos(mouseX + off.x(), mouseY + off.y());
    }
}
