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
        if (!LuckysWardrobeConfig.get().enabled) {
            return;
        }

        // Curios
        LuckysWardrobeConfig.get().scarfResistance.apply(this);
        LuckysWardrobeConfig.get().leatherApronResistance.apply(this);
        LuckysWardrobeConfig.get().hardenedLeatherApronResistance.apply(this);
        LuckysWardrobeConfig.get().butchersApronResistance.apply(this);
        LuckysWardrobeConfig.get().clericsApronResistance.apply(this);
        LuckysWardrobeConfig.get().chitonResistance.apply(this);
        LuckysWardrobeConfig.get().woolVestResistance.apply(this);

        // Clothing + Armor
        LuckysWardrobeConfig.get().hatResistance.apply(this);
        LuckysWardrobeConfig.get().topHatResistance.apply(this);
        LuckysWardrobeConfig.get().explorerHatResistance.apply(this);
        LuckysWardrobeConfig.get().farmersHatResistance.apply(this);
        LuckysWardrobeConfig.get().blacksmithsMaskResistance.apply(this);
        LuckysWardrobeConfig.get().chefHatResistance.apply(this);
        LuckysWardrobeConfig.get().witchHatResistance.apply(this);
        LuckysWardrobeConfig.get().foxHatResistance.apply(this);
        LuckysWardrobeConfig.get().snowFoxHatResistance.apply(this);
        LuckysWardrobeConfig.get().wolfHatResistance.apply(this);
        LuckysWardrobeConfig.get().pandaHatResistance.apply(this);
        LuckysWardrobeConfig.get().beeHatResistance.apply(this);
        LuckysWardrobeConfig.get().taigaSetResistances.apply(this);
        LuckysWardrobeConfig.get().snowySetResistances.apply(this);
        LuckysWardrobeConfig.get().savannaSetResistances.apply(this);
        LuckysWardrobeConfig.get().swampySetResistances.apply(this);
        LuckysWardrobeConfig.get().jungleSetResistances.apply(this);
        LuckysWardrobeConfig.get().desertSetResistances.apply(this);
        LuckysWardrobeConfig.get().entertainersSetResistances.apply(this);
    }
}
