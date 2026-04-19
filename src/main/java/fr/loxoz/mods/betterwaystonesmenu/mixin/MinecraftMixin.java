package fr.loxoz.mods.betterwaystonesmenu.mixin;

import fr.loxoz.mods.betterwaystonesmenu.BetterWaystonesMenu;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(Minecraft.class)
public class MinecraftMixin {
    @ModifyVariable(method = "setScreen", at = @At("HEAD"), argsOnly = true)
    private Screen onSetScreen(Screen screen) {
        Minecraft client = (Minecraft) (Object) this;
        if (client.player != null) {
            return BetterWaystonesMenu.inst().getScreenOpenHandler().onScreenOpen(screen, client.player.getInventory());
        }
        return screen;
    }
}
