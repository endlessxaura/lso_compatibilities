package com.endlessxaura.lso_compatibilities.data.providers.thirst;

import java.util.concurrent.CompletableFuture;

import com.endlessxaura.lso_compatibilities.ModIds;
import com.endlessxaura.lso_compatibilities.config.GeneralConfig;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import sfiomn.legendarysurvivaloverhaul.api.data.providers.ThirstDataProvider;

public class TwilightForestThirstProvider extends ThirstDataProvider {

    public TwilightForestThirstProvider(PackOutput output, CompletableFuture<Provider> lookupProvider, ExistingFileHelper fileHelper) {
        super(ModIds.TwilightForest, output, lookupProvider, fileHelper);
    }

    @Override
    public void generate(Provider arg0, ExistingFileHelper arg1) {
        GeneralConfig.fruitThirst.apply(this,
            "raspberry",
            "blueberry",
            "blackberry",
            "maloberry",
            "blightberry",
            "duskberry",
            "skyberry",
            "stingberry"
        );
        GeneralConfig.fruitMedleyThirst.apply(this, "berry_medley");
        GeneralConfig.dirtyWater.apply(this, "gelatinous_slime_drop", "gelatinous_maze_slime_drop");
        GeneralConfig.water.apply(this, "moss_soup");
    }
    
}
