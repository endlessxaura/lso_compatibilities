package com.endlessxaura.lso_aether_compat.data.providers;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

import javax.annotation.Nonnull;

import com.endlessxaura.lso_aether_compat.LSOAetherCompat;
import com.endlessxaura.lso_aether_compat.ModIds;

/*
    Creates temperature data for blocks and items within Aether
*/
public class AetherTemperatureProvider extends ConditionalTemperatureDataProvider {

    public AetherTemperatureProvider(PackOutput output, @Nonnull CompletableFuture<HolderLookup.Provider> lookupProvider,ExistingFileHelper fileHelper) {
        super(ModIds.Aether, output, lookupProvider, fileHelper);
    }

    @Override
    public void generate(HolderLookup.Provider provider, ExistingFileHelper existingFileHelper) {
        if (!LSOAetherCompat.AetherConfig.enabled) {
            return;
        }

        // Dimensions
        dimension("the_aether").temperature(LSOAetherCompat.AetherConfig.aetherDimensionTemperature);

        // Blocks
        block("freezer")
                .addTemperature(temperatureBlock(-6.0f).addProperty("lit", "true"))
                .addTemperature(temperatureBlock(0.0f).addProperty("lit", "false"));
        block("sun_altar").addTemperature(temperatureBlock(3.0f));

        // Held items
        item("ambrosium_torch").temperature(1.0f);
        
        // Armor
        LSOAetherCompat.AetherConfig.zaniteArmorResistances.apply(this);
        LSOAetherCompat.AetherConfig.gravititeArmorResistances.apply(this);
        LSOAetherCompat.AetherConfig.neptuneArmorResistances.apply(this);
        LSOAetherCompat.AetherConfig.valkyrieArmorResistances.apply(this);
        LSOAetherCompat.AetherConfig.phoenixArmorResistances.apply(this);
        LSOAetherCompat.AetherConfig.obsidianArmorResistances.apply(this);
        LSOAetherCompat.AetherConfig.leatherGloveResistances.apply(this);
        LSOAetherCompat.AetherConfig.ironGloveResistances.apply(this);
        LSOAetherCompat.AetherConfig.goldenGloveResistances.apply(this);
        LSOAetherCompat.AetherConfig.diamondGloveResistances.apply(this);
        LSOAetherCompat.AetherConfig.netheriteGloveResistances.apply(this);
        LSOAetherCompat.AetherConfig.sentryBootResistance.apply(this);

        // Biomes (ones not included don't have a modification)
        biome("skyroot_meadow").temperature(1.0f).isDry(false);
    }
}
