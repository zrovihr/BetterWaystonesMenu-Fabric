package fr.loxoz.mods.betterwaystonesmenu;

import fr.loxoz.mods.betterwaystonesmenu.config.BWMConfig;
import fr.loxoz.mods.betterwaystonesmenu.handler.ScreenOpenHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

import java.util.Optional;

public class BetterWaystonesMenu {
    public static final String MOD_ID = "betterwaystonesmenu";
    private static BetterWaystonesMenu instance = null;
    private ScreenOpenHandler screenOpenHandler = null;
    private BWMConfig config;

    public static BetterWaystonesMenu inst() {
        if (instance == null) {
            instance = new BetterWaystonesMenu();
        }
        return instance;
    }

    private BetterWaystonesMenu() {
        config = BWMConfig.load();
    }

    public void initClient() {
        screenOpenHandler = new ScreenOpenHandler();
        // In Fabric, we'll use Mixins instead of Forge events for screen opening
    }

    public void openOriginalScreen(Screen screen) {
        screenOpenHandler.ignoreNextMenu = true;
        Minecraft.getInstance().setScreen(screen);
    }

    public BWMConfig config() { return config; }

    public ScreenOpenHandler getScreenOpenHandler() {
        return screenOpenHandler;
    }
}
