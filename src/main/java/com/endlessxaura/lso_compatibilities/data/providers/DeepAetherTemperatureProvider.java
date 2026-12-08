package com.endlessxaura.lso_compatibilities.data.providers;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

import javax.annotation.Nonnull;

import com.endlessxaura.lso_compatibilities.ModIds;
import com.endlessxaura.lso_compatibilities.config.DeepAetherConfig;
import com.endlessxaura.lso_compatibilities.data.providers.utils.ConditionalTemperatureDataProvider;

public class DeepAetherTemperatureProvider extends ConditionalTemperatureDataProvider {

    public DeepAetherTemperatureProvider(PackOutput output, @Nonnull CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper fileHelper) {
        super(ModIds.DeepAether, output, lookupProvider, fileHelper);
    }

    @Override
    public void generate(HolderLookup.Provider provider, ExistingFileHelper existingFileHelper) {
        DeepAetherConfig config = new DeepAetherConfig();

        // Biomes
        config.cloudBiome.apply(this);
        config.aerglowForestBiome.apply(this);
        config.goldenGroveBiome.apply(this);
        config.aerglowForestBiome.apply(this);
        config.blueAerglowForestBiome.apply(this);
        config.mysticAerglowForestBiome.apply(this);
        config.goldenHeightsBiome.apply(this);
        config.goldenGroveBiome.apply(this);
        config.luminscentForestBiome.apply(this);
        config.yagwoodSwampBiome.apply(this);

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
