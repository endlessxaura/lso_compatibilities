package com.endlessxaura.lso_aether_compat.data.providers;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

import javax.annotation.Nonnull;

import com.endlessxaura.lso_aether_compat.LSOAetherCompat;

/*
    Creates temperature data for blocks and items within Aether
*/
public class AetherTemperatureProvider extends ConditionalTemperatureDataProvider {

    public AetherTemperatureProvider(PackOutput output, @Nonnull CompletableFuture<HolderLookup.Provider> lookupProvider,ExistingFileHelper fileHelper) {
        super("aether", output, lookupProvider, fileHelper);
    }

    @Override
    public void generate(HolderLookup.Provider provider, ExistingFileHelper existingFileHelper) {
        if (!LSOAetherCompat.Config.enabled) {
            return;
        }

        // Dimensions
        dimension("the_aether").temperature(LSOAetherCompat.Config.aetherDimensionTemperature);

        // Blocks
        block("freezer")
                .addTemperature(temperatureBlock(-6.0f).addProperty("lit", "true"))
                .addTemperature(temperatureBlock(0.0f).addProperty("lit", "false"));
        block("sun_altar").addTemperature(temperatureBlock(3.0f));

        // Held items
        item("ambrosium_torch").temperature(1.0f);
        
        // Armor
        LSOAetherCompat.Config.zaniteArmorResistances.apply(this);
        LSOAetherCompat.Config.gravititeArmorResistances.apply(this);
        LSOAetherCompat.Config.neptuneArmorResistances.apply(this);
        LSOAetherCompat.Config.valkyrieArmorResistances.apply(this);
        LSOAetherCompat.Config.phoenixArmorResistances.apply(this);
        LSOAetherCompat.Config.obsidianArmorResistances.apply(this);
        LSOAetherCompat.Config.leatherGloveResistances.apply(this);
        LSOAetherCompat.Config.ironGloveResistances.apply(this);
        LSOAetherCompat.Config.goldenGloveResistances.apply(this);
        LSOAetherCompat.Config.diamondGloveResistances.apply(this);
        LSOAetherCompat.Config.netheriteGloveResistances.apply(this);
        LSOAetherCompat.Config.sentryBootResistance.apply(this);

        // Biomes (ones not included don't have a modification)
        biome("skyroot_meadow").temperature(1.0f).isDry(false);
    }
}
