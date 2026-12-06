package com.endlessxaura.lso_compatibilities.data.providers;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

import javax.annotation.Nonnull;

import com.endlessxaura.lso_compatibilities.ModIds;
import com.endlessxaura.lso_compatibilities.config.AetherConfig;

/*
    Creates temperature data for blocks and items within Aether
*/
public class AetherTemperatureProvider extends ConditionalTemperatureDataProvider {

    public AetherTemperatureProvider(PackOutput output, @Nonnull CompletableFuture<HolderLookup.Provider> lookupProvider,ExistingFileHelper fileHelper) {
        super(ModIds.Aether, output, lookupProvider, fileHelper);
    }

    @Override
    public void generate(HolderLookup.Provider provider, ExistingFileHelper existingFileHelper) {
        if (!AetherConfig.get().enabled) {
            return;
        }

        // Dimensions
        dimension("the_aether").temperature(AetherConfig.get().aetherDimensionTemperature);

        // Blocks
        block("freezer")
                .addTemperature(temperatureBlock(-6.0f).addProperty("lit", "true"))
                .addTemperature(temperatureBlock(0.0f).addProperty("lit", "false"));
        block("sun_altar").addTemperature(temperatureBlock(3.0f));

        // Held items
        item("ambrosium_torch").temperature(1.0f);
        
        // Armor
        AetherConfig.get().zaniteArmorResistances.apply(this);
        AetherConfig.get().gravititeArmorResistances.apply(this);
        AetherConfig.get().neptuneArmorResistances.apply(this);
        AetherConfig.get().valkyrieArmorResistances.apply(this);
        AetherConfig.get().phoenixArmorResistances.apply(this);
        AetherConfig.get().obsidianArmorResistances.apply(this);
        AetherConfig.get().leatherGloveResistances.apply(this);
        AetherConfig.get().ironGloveResistances.apply(this);
        AetherConfig.get().goldenGloveResistances.apply(this);
        AetherConfig.get().diamondGloveResistances.apply(this);
        AetherConfig.get().netheriteGloveResistances.apply(this);
        AetherConfig.get().sentryBootResistance.apply(this);

        // Curios
        AetherConfig.get().basicCapeResistance.apply(this, "white_cape");
        AetherConfig.get().basicCapeResistance.apply(this, "yellow_cape");
        AetherConfig.get().basicCapeResistance.apply(this, "red_cape");
        AetherConfig.get().basicCapeResistance.apply(this, "blue_cape");
        AetherConfig.get().agilityCapeResistance.apply(this);
        AetherConfig.get().swetCapeResistance.apply(this);
        AetherConfig.get().invisibilityCloakResistance.apply(this);
        AetherConfig.get().valkyrieCapeResistance.apply(this);

        // Biomes (ones not included don't have a modification)
        biome("skyroot_meadow").temperature(1.0f).isDry(false);
    }
}
