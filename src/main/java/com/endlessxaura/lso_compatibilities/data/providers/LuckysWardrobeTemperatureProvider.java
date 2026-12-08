package com.endlessxaura.lso_compatibilities.data.providers;

import java.util.concurrent.CompletableFuture;

import javax.annotation.Nonnull;

import com.endlessxaura.lso_compatibilities.ModIds;
import com.endlessxaura.lso_compatibilities.config.LuckysWardrobeConfig;
import com.endlessxaura.lso_compatibilities.data.providers.utils.ConditionalTemperatureDataProvider;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class LuckysWardrobeTemperatureProvider extends ConditionalTemperatureDataProvider {
    
    public LuckysWardrobeTemperatureProvider(PackOutput output, @Nonnull CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper fileHelper) {
        super(ModIds.LuckysWardrobe, output, lookupProvider, fileHelper);
    }

    @Override 
    public void generate(Provider arg0, ExistingFileHelper arg1) {
        LuckysWardrobeConfig config = new LuckysWardrobeConfig();

        // Curios
        config.scarfResistance.apply(this);
        config.leatherApronResistance.apply(this);
        config.hardenedLeatherApronResistance.apply(this);
        config.butchersApronResistance.apply(this);
        config.clericsApronResistance.apply(this);
        config.chitonResistance.apply(this);
        config.woolVestResistance.apply(this);

        // Clothing + Armor
        config.hatResistance.apply(this);
        config.topHatResistance.apply(this);
        config.explorerHatResistance.apply(this);
        config.farmersHatResistance.apply(this);
        config.blacksmithsMaskResistance.apply(this);
        config.chefHatResistance.apply(this);
        config.witchHatResistance.apply(this);
        config.foxHatResistance.apply(this);
        config.snowFoxHatResistance.apply(this);
        config.wolfHatResistance.apply(this);
        config.pandaHatResistance.apply(this);
        config.beeHatResistance.apply(this);
        config.taigaSetResistances.apply(this);
        config.snowySetResistances.apply(this);
        config.savannaSetResistances.apply(this);
        config.swampySetResistances.apply(this);
        config.jungleSetResistances.apply(this);
        config.desertSetResistances.apply(this);
        config.entertainersSetResistances.apply(this);
    }
}
