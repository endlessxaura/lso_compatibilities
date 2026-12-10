package com.endlessxaura.lso_compatibilities.data.providers.temperature;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

import java.util.concurrent.CompletableFuture;

import javax.annotation.Nonnull;

import com.endlessxaura.lso_compatibilities.ModIds;
import com.endlessxaura.lso_compatibilities.config.DeepAetherConfig;
import com.endlessxaura.lso_compatibilities.config.GeneralConfig;

public class DeepAetherTemperatureProvider extends TemperatureDataProvider {

    public DeepAetherTemperatureProvider(PackOutput output, @Nonnull CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper fileHelper) {
        super(ModIds.DeepAether, output, lookupProvider, fileHelper);
    }

    @Override
    public void generate(HolderLookup.Provider provider, ExistingFileHelper existingFileHelper) {
        DeepAetherConfig config = new DeepAetherConfig();

        // Biomes
        config.cloudBiome.apply(this);
        GeneralConfig.Biome.plains.apply(this, 
            "aerlavender_fields"
        );
        GeneralConfig.Biome.forest.apply(this,
            "aerglow_forest",
            "blue_aerglow_forest",
            "mystic_aerglow_forest",
            "luminescent_forest"
        );
        GeneralConfig.Biome.swamp.apply(this, 
            "yagroot_swamp"
        );
        config.goldenGroveBiome.apply(this);
        config.goldenHeightsBiome.apply(this);

        // Held
        config.sunCoreTemp.apply(this);
        config.afterburnerTemp.apply(this);

        // Armor
        config.skyjadeArmorResistances.apply(this);
        config.stratusArmorResistances.apply(this);
        config.stormforgedArmorResistances.apply(this);

        // Curios
        config.cloudCapeResistance.apply(this);
    }
}
