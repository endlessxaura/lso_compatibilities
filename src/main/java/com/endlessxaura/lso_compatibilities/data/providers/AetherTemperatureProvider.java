package com.endlessxaura.lso_compatibilities.data.providers;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

import javax.annotation.Nonnull;

import com.endlessxaura.lso_compatibilities.ModIds;
import com.endlessxaura.lso_compatibilities.config.AetherConfig;
import com.endlessxaura.lso_compatibilities.data.providers.utils.ConditionalTemperatureDataProvider;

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

        // Biomes (ones not included don't have a modification)
        AetherConfig.get().skyrootMeadowBiome.apply(this);
        AetherConfig.get().skyrootGroveBiome.apply(this);
        AetherConfig.get().skyrootWoodlandBiome.apply(this);
        AetherConfig.get().skyrootForestBiome.apply(this);

        // Blocks
        AetherConfig.get().freezerBlock.apply(this);
        AetherConfig.get().sunAltar.apply(this);
        AetherConfig.get().coldAercloudTemperature.apply(this);
        AetherConfig.get().blueAercloudTemperature.apply(this);
        AetherConfig.get().goldenAercloudTemperature.apply(this);
        AetherConfig.get().icestoneTemperature.apply(
            this, 
            "icestone", 
            "icestone_stairs", 
            "icestone_slab", 
            "icestone_wall"
        );
        AetherConfig.get().hellfireTemperature.apply(
            this,
            "hellfire_stone",
            "locked_hellfire_stone",
            "trapped_hellfire_stone",
            "boss_doorway_hellfire_stone",
            "treasure_doorway_hellfire_stone",
            "hellfire_stairs",
            "hellfire_slab",
            "hellfire_wall",
            "light_hellfire_stone",
            "locked_light_hellfire_stone",
            "trapped_light_hellfire_stone",
            "boss_doorway_light_hellfire_stone",
            "treasure_doorway_light_hellfire_stone"
        );

        // Held items
        AetherConfig.get().ambrosiumTorch.apply(this);
        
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
    }
}
