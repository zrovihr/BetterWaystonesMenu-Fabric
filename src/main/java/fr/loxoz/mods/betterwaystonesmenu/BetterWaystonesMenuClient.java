package fr.loxoz.mods.betterwaystonesmenu;

import net.fabricmc.api.ClientModInitializer;

public class BetterWaystonesMenuClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BetterWaystonesMenu.inst().initClient();
    }
}
