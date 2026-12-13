package com.endlessxaura.lso_compatibilities.data.providers.thirst;

import java.util.concurrent.CompletableFuture;

import com.endlessxaura.lso_compatibilities.ModIds;
import com.endlessxaura.lso_compatibilities.config.GeneralConfig;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import sfiomn.legendarysurvivaloverhaul.api.data.providers.ThirstDataProvider;

public class MinecoloniesThirstProvider extends ThirstDataProvider {

    public MinecoloniesThirstProvider(PackOutput output, CompletableFuture<Provider> lookupProvider, ExistingFileHelper fileHelper) {
        super(ModIds.Minecolonies, output, lookupProvider, fileHelper);
    }

    @Override
    public void generate(Provider arg0, ExistingFileHelper arg1) {
        GeneralConfig.water.apply(this, "mint_tea");
        GeneralConfig.soupThirst.apply(this, 
            "eggdrop_soup",
            "veggie_soup",
            "congee",
            "borscht",
            "lamb_stew",
            "ramen",
            "stew_trencher",
            "pottage",
            "chicken_broth",
            "potato_soup",
            "squash_soup",
            "pea_soup",
            "corn_chowder",
            "cabochis"
        );
    }
}
