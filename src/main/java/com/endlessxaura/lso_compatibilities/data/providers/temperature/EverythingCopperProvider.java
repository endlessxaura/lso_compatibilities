package com.endlessxaura.lso_compatibilities.data.providers.temperature;

import java.util.concurrent.CompletableFuture;

import com.endlessxaura.lso_compatibilities.ModIds;
import com.endlessxaura.lso_compatibilities.config.GeneralConfig;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

public class EverythingCopperProvider extends TemperatureDataProvider {

    public EverythingCopperProvider(PackOutput output, CompletableFuture<Provider> lookupProvider, ExistingFileHelper fileHelper) {
        super(ModIds.EverythingCopper, output, lookupProvider, fileHelper);
    }

    @Override
    public void generate(Provider arg0, ExistingFileHelper arg1) {
        GeneralConfig.Armor.iron.apply(this, "copper");
    }
    
}
