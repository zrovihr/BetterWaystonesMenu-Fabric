package fr.loxoz.mods.betterwaystonesmenu.handler;

import fr.loxoz.mods.betterwaystonesmenu.BetterWaystonesMenu;
import fr.loxoz.mods.betterwaystonesmenu.gui.BWMScreenUpgrader;
import net.blay09.mods.waystones.client.gui.screen.SharestoneSelectionScreen;
import net.blay09.mods.waystones.client.gui.screen.WaystoneSelectionScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.world.entity.player.Inventory;

import java.util.HashMap;
import java.util.Map;

public class ScreenOpenHandler {
    public boolean ignoreNextMenu = false;

    private final Map<Class<?>, ScreenSupplier> supplierMap = new HashMap<>() {{
        put(WaystoneSelectionScreen.class, (original, playerInventory) -> BWMScreenUpgrader.createFrom((WaystoneSelectionScreen) original, playerInventory));
        put(SharestoneSelectionScreen.class, (original, playerInventory) -> BWMScreenUpgrader.createFrom((SharestoneSelectionScreen) original, playerInventory));
    }};

    public Screen onScreenOpen(Screen screen, Inventory playerInventory) {
        if (screen == null) return null;
        if (BetterWaystonesMenu.inst().config().disabled) return screen;
        ScreenSupplier supplier = supplierMap.get(screen.getClass());
        if (supplier == null) return screen;
        if (ignoreNextMenu) {
            ignoreNextMenu = false;
            return screen;
        }
        try {
            return supplier.supply(screen, playerInventory);
        } catch (Exception ex) {
            ex.printStackTrace();
            return screen;
        }
    }

    @FunctionalInterface
    public interface ScreenSupplier {
        Screen supply(Screen original, Inventory playerInventory);
    }
}
