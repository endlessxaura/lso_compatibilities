package com.endlessxaura.lso_compatibilities.data.providers.temperature;

import java.util.concurrent.CompletableFuture;

import com.endlessxaura.lso_compatibilities.ModIds;
import com.endlessxaura.lso_compatibilities.config.GeneralConfig;
import com.endlessxaura.lso_compatibilities.config.ImmersiveArmorsConfig;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

public class ImmersiveArmorsTemperatureProvider extends TemperatureDataProvider {

    public ImmersiveArmorsTemperatureProvider(PackOutput output, CompletableFuture<Provider> lookupProvider, ExistingFileHelper fileHelper) {
        super(ModIds.ImmersiveArmors, output, lookupProvider, fileHelper);
    }

    @Override
    public void generate(Provider arg0, ExistingFileHelper arg1) {
        GeneralConfig.Armor.leather.apply(this, "bone");
        ImmersiveArmorsConfig.witherSet.apply(this);
        ImmersiveArmorsConfig.warriorSet.apply(this);
        ImmersiveArmorsConfig.heavySet.apply(this);
        ImmersiveArmorsConfig.robeSet.apply(this);
        ImmersiveArmorsConfig.slimeSet.apply(this);
        ImmersiveArmorsConfig.divineSet.apply(this);
        GeneralConfig.Armor.snow.apply(this, "prismarine");
        ImmersiveArmorsConfig.woodenSet.apply(this);
        ImmersiveArmorsConfig.steampunk.apply(this);
    }
    
}
