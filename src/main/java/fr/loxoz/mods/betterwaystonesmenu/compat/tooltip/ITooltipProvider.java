package fr.loxoz.mods.betterwaystonesmenu.compat.tooltip;

import net.minecraft.network.chat.Component;

import java.util.List;

public interface ITooltipProvider {
    boolean shouldShowTooltip();
    List<Component> getTooltipComponents();
}
