package com.endlessxaura.lso_compatibilities.data.providers.temperature;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

import java.util.concurrent.CompletableFuture;

import javax.annotation.Nonnull;

import com.endlessxaura.lso_compatibilities.ModIds;
import com.endlessxaura.lso_compatibilities.config.AetherConfig;
import com.endlessxaura.lso_compatibilities.config.GeneralConfig;

/*
    Creates temperature data for blocks and items within Aether
*/
public class AetherTemperatureProvider extends TemperatureDataProvider {

    public AetherTemperatureProvider(PackOutput output, @Nonnull CompletableFuture<HolderLookup.Provider> lookupProvider,ExistingFileHelper fileHelper) {
        super(ModIds.Aether, output, lookupProvider, fileHelper);
    }

    @Override
    public void generate(HolderLookup.Provider provider, ExistingFileHelper existingFileHelper) {
        AetherConfig config = new AetherConfig();

        // World
        config.aetherDimensionTemperature.apply(this);
        GeneralConfig.Biome.plains.apply(
            this,
            "skyroot_meadow"
        );
        GeneralConfig.Biome.forest.apply(
            this,
            "skyroot_woodland", 
            "skyroot_forest",
            "skyroot_grove"
        );

        // Blocks
        config.freezerBlock.apply(this);
        config.sunAltar.apply(this);
        config.coldAercloudTemperature.apply(this);
        config.blueAercloudTemperature.apply(this);
        config.goldenAercloudTemperature.apply(this);
        config.icestoneTemperature.apply(
            this, 
            "icestone", 
            "icestone_stairs", 
            "icestone_slab", 
            "icestone_wall"
        );
        config.hellfireTemperature.apply(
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
        config.ambrosiumTorch.apply(this);
        
        // Armor
        config.zaniteArmorResistances.apply(this);
        config.gravititeArmorResistances.apply(this);
        config.neptuneArmorResistances.apply(this);
        config.valkyrieArmorResistances.apply(this);
        config.phoenixArmorResistances.apply(this);
        config.obsidianArmorResistances.apply(this);
        config.leatherGloveResistances.apply(this);
        config.ironGloveResistances.apply(this);
        config.goldenGloveResistances.apply(this);
        config.diamondGloveResistances.apply(this);
        config.netheriteGloveResistances.apply(this);
        config.sentryBootResistance.apply(this);

        // Curios
        config.basicCapeResistance.apply(this, "white_cape");
        config.basicCapeResistance.apply(this, "yellow_cape");
        config.basicCapeResistance.apply(this, "red_cape");
        config.basicCapeResistance.apply(this, "blue_cape");
        config.agilityCapeResistance.apply(this);
        config.swetCapeResistance.apply(this);
        config.invisibilityCloakResistance.apply(this);
        config.valkyrieCapeResistance.apply(this);
    }
}
