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
        LuckysArmoryConfig config = new LuckysArmoryConfig();

        // Armor
        config.heavyIronArmorResistances.apply(this);
        config.heavyGoldenArmorResistances.apply(this);
        config.heavyDiamondArmorResistances.apply(this);
        config.heavyNetheriteArmorResistances.apply(this);
        config.lightIronArmorResistances.apply(this);
        config.lightGoldenArmorResistances.apply(this);
        config.lightDiamondArmorResistances.apply(this);
        config.lightNetheriteArmorResistances.apply(this);
    }
}
