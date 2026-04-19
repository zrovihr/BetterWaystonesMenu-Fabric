package fr.loxoz.mods.betterwaystonesmenu.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class BWMConfig {
    public BWMSortMode sortMode = BWMSortMode.NAME;
    public boolean focusSearch = true;
    public boolean reducedMotion = false;
    public double menuHeightScale = 0.66d;
    public boolean specialCharsFirst = true;
    public boolean weightedSearch = true;
    public boolean disabled = false;

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH = FabricLoader.getInstance().getConfigDir().resolve("betterwaystonesmenu.json");

    public static BWMConfig load() {
        if (!Files.exists(CONFIG_PATH)) {
            BWMConfig config = new BWMConfig();
            config.save();
            return config;
        }

        try {
            return GSON.fromJson(Files.newBufferedReader(CONFIG_PATH), BWMConfig.class);
        } catch (IOException e) {
            e.printStackTrace();
            return new BWMConfig();
        }
    }

    public void save() {
        try {
            Files.writeString(CONFIG_PATH, GSON.toJson(this));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
