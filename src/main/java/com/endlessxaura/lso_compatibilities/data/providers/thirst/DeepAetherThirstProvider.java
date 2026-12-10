package com.endlessxaura.lso_compatibilities.data.providers.thirst;

import java.util.concurrent.CompletableFuture;

import com.endlessxaura.lso_compatibilities.ModIds;
import com.endlessxaura.lso_compatibilities.config.GeneralConfig;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import sfiomn.legendarysurvivaloverhaul.api.data.providers.ThirstDataProvider;

public class DeepAetherThirstProvider extends ThirstDataProvider {
    

    public DeepAetherThirstProvider(PackOutput output, CompletableFuture<Provider> lookupProvider, ExistingFileHelper fileHelper) {
        super(ModIds.DeepAether, output, lookupProvider, fileHelper);
    }

    @Override
    public void generate(Provider arg0, ExistingFileHelper arg1) {
        GeneralConfig.fruitThirst.apply(this, "goldenleaf_berries");
        GeneralConfig.potionThirst.apply(this, "antidote");
        GeneralConfig.potionThirst.apply(this, "enchanted_antidote");
    }
}
