package com.endlessxaura.lso_compatibilities.data.providers;

import java.util.concurrent.CompletableFuture;

import javax.annotation.Nonnull;

import com.endlessxaura.lso_compatibilities.ModIds;
import com.endlessxaura.lso_compatibilities.config.LuckysArmoryConfig;
import com.endlessxaura.lso_compatibilities.data.providers.utils.ConditionalTemperatureDataProvider;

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
        if (!LuckysArmoryConfig.get().enabled) {
            return;
        }

        // Armor
        LuckysArmoryConfig.get().heavyIronArmorResistances.apply(this);
        LuckysArmoryConfig.get().heavyGoldenArmorResistances.apply(this);
        LuckysArmoryConfig.get().heavyDiamondArmorResistances.apply(this);
        LuckysArmoryConfig.get().heavyNetheriteArmorResistances.apply(this);
        LuckysArmoryConfig.get().lightIronArmorResistances.apply(this);
        LuckysArmoryConfig.get().lightGoldenArmorResistances.apply(this);
        LuckysArmoryConfig.get().lightDiamondArmorResistances.apply(this);
        LuckysArmoryConfig.get().lightNetheriteArmorResistances.apply(this);
    }
}
