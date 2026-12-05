package com.endlessxaura.lso_aether_compat.data.providers;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

import java.util.concurrent.CompletableFuture;

import com.endlessxaura.lso_aether_compat.utils.ArmorResistances;

public class AetherTemperatureProvider extends TemperatureDataProvider {

    public AetherTemperatureProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
            ExistingFileHelper fileHelper) {
        super("aether", output, lookupProvider, fileHelper);
    }

    @Override
    public void generate(HolderLookup.Provider provider, ExistingFileHelper existingFileHelper) {
        dimension("the_aether").temperature(13);

        // Blocks
        block("freezer")
                .addTemperature(temperatureBlock(-6.0f).addProperty("lit", "true"))
                .addTemperature(temperatureBlock(0.0f).addProperty("lit", "false"));
        block("sun_altar").addTemperature(temperatureBlock(3.0f));

        // Held
        item("ambrosium_torch").temperature(1.0f);
        
        // Armor
        ArmorResistances.generate(this, "zanite", ArmorResistances.ResistanceType.COLD, ArmorResistances.ResistanceSize.SMALL);
        ArmorResistances.generate(this, "gravitite", ArmorResistances.ResistanceType.COLD, ArmorResistances.ResistanceSize.SMALL);
        ArmorResistances.generate(this, "neptune", ArmorResistances.ResistanceType.COLD, ArmorResistances.ResistanceSize.LARGE);
        ArmorResistances.generate(this, "valkyrie", ArmorResistances.ResistanceType.BOTH, ArmorResistances.ResistanceSize.MEDIUM);
        ArmorResistances.generate(this, "phoenix", ArmorResistances.ResistanceType.HEAT, ArmorResistances.ResistanceSize.XL);
        ArmorResistances.generate(this, "obsidian", ArmorResistances.ResistanceType.HEAT, ArmorResistances.ResistanceSize.XL);
        item("sentry_boots").coldResistance(0.5f);

        // Biomes (ones not included don't have a modification)
        biome("skyroot_meadow").temperature(1.0f).isDry(false);
    }
}
