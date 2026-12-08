package com.endlessxaura.lso_compatibilities.data.providers;

import java.util.concurrent.CompletableFuture;

import javax.annotation.Nonnull;

import com.endlessxaura.lso_compatibilities.ModIds;
import com.endlessxaura.lso_compatibilities.config.LuckysArmorConfig;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class LuckysArmorTemperatureProvider extends ConditionalTemperatureDataProvider {
     public LuckysArmorTemperatureProvider(PackOutput output, @Nonnull CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper fileHelper) {
        super(ModIds.LuckysArmory, output, lookupProvider, fileHelper);
    }

    @Override 
    public void generate(Provider arg0, ExistingFileHelper arg1) {
        if (!LuckysArmorConfig.get().enabled) {
            return;
        }

        // Armor
        LuckysArmorConfig.get().heavyIronArmorResistances.apply(this);
        LuckysArmorConfig.get().heavyGoldenArmorResistances.apply(this);
        LuckysArmorConfig.get().heavyDiamondArmorResistances.apply(this);
        LuckysArmorConfig.get().heavyNetheriteArmorResistances.apply(this);
        LuckysArmorConfig.get().lightIronArmorResistances.apply(this);
        LuckysArmorConfig.get().lightGoldenArmorResistances.apply(this);
        LuckysArmorConfig.get().lightDiamondArmorResistances.apply(this);
        LuckysArmorConfig.get().lightNetheriteArmorResistances.apply(this);
    }
}
