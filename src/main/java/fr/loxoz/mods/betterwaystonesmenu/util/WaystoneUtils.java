package fr.loxoz.mods.betterwaystonesmenu.util;

import net.blay09.mods.waystones.api.Waystone;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.Font;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public class WaystoneUtils {
    public static MutableComponent getTrimmedWaystoneName(Waystone waystone, Font font, int maxWidth) {
        if (!waystone.hasName()) return Component.translatable("gui.waystones.waystone_selection.unnamed_waystone").withStyle(s -> s.withColor(ChatFormatting.GRAY));
        return Utils.trimTextWidth(waystone.getName().getString(), font, maxWidth);
    }
}
