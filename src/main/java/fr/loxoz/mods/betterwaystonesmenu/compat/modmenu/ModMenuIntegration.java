package fr.loxoz.mods.betterwaystonesmenu.compat.modmenu;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import fr.loxoz.mods.betterwaystonesmenu.BetterWaystonesMenu;
import fr.loxoz.mods.betterwaystonesmenu.config.BWMConfig;
import fr.loxoz.mods.betterwaystonesmenu.config.BWMSortMode;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.network.chat.Component;

public class ModMenuIntegration implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> {
            BWMConfig config = BetterWaystonesMenu.inst().config();
            ConfigBuilder builder = ConfigBuilder.create()
                    .setParentScreen(parent)
                    .setTitle(Component.translatable("title.betterwaystonesmenu.config"));

            ConfigCategory general = builder.getOrCreateCategory(Component.translatable("category.betterwaystonesmenu.general"));
            ConfigEntryBuilder entryBuilder = builder.entryBuilder();

            general.addEntry(entryBuilder.startEnumSelector(Component.translatable("option.betterwaystonesmenu.sortMode"), BWMSortMode.class, config.sortMode)
                    .setDefaultValue(BWMSortMode.NAME)
                    .setSaveConsumer(newValue -> config.sortMode = newValue)
                    .build());

            general.addEntry(entryBuilder.startBooleanToggle(Component.translatable("option.betterwaystonesmenu.focusSearch"), config.focusSearch)
                    .setDefaultValue(true)
                    .setSaveConsumer(newValue -> config.focusSearch = newValue)
                    .build());

            general.addEntry(entryBuilder.startBooleanToggle(Component.translatable("option.betterwaystonesmenu.reducedMotion"), config.reducedMotion)
                    .setDefaultValue(false)
                    .setSaveConsumer(newValue -> config.reducedMotion = newValue)
                    .build());

            general.addEntry(entryBuilder.startDoubleField(Component.translatable("option.betterwaystonesmenu.menuHeightScale"), config.menuHeightScale)
                    .setDefaultValue(0.66d)
                    .setMin(0.4d)
                    .setMax(0.8d)
                    .setSaveConsumer(newValue -> config.menuHeightScale = newValue)
                    .build());

            ConfigCategory advanced = builder.getOrCreateCategory(Component.translatable("category.betterwaystonesmenu.advanced"));
            advanced.addEntry(entryBuilder.startBooleanToggle(Component.translatable("option.betterwaystonesmenu.specialCharsFirst"), config.specialCharsFirst)
                    .setDefaultValue(true)
                    .setSaveConsumer(newValue -> config.specialCharsFirst = newValue)
                    .build());

            advanced.addEntry(entryBuilder.startBooleanToggle(Component.translatable("option.betterwaystonesmenu.weightedSearch"), config.weightedSearch)
                    .setDefaultValue(true)
                    .setSaveConsumer(newValue -> config.weightedSearch = newValue)
                    .build());

            advanced.addEntry(entryBuilder.startBooleanToggle(Component.translatable("option.betterwaystonesmenu.disabled"), config.disabled)
                    .setDefaultValue(false)
                    .setSaveConsumer(newValue -> config.disabled = newValue)
                    .build());

            builder.setSavingRunnable(config::save);

            return builder.build();
        };
    }
}
