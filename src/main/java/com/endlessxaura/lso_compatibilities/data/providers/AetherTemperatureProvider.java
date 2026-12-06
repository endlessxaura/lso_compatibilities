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

        // Biomes (ones not included don't have a modification)
        AetherConfig.get().skyrootMeadowBiome.apply(this);
        AetherConfig.get().skyrootGroveBiome.apply(this);
        AetherConfig.get().skyrootWoodlandBiome.apply(this);
        AetherConfig.get().skyrootForestBiome.apply(this);

        // Blocks
        AetherConfig.get().litFreezerBlock.apply(this);
        AetherConfig.get().sunAltar.apply(this);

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
