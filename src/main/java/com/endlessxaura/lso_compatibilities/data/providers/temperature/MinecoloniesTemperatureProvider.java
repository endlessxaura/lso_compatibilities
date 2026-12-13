package com.endlessxaura.lso_compatibilities.data.providers.temperature;

import java.util.concurrent.CompletableFuture;

import com.endlessxaura.lso_compatibilities.ModIds;
import com.endlessxaura.lso_compatibilities.config.GeneralConfig;
import com.endlessxaura.lso_compatibilities.config.MinecoloniesConfig;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

public class MinecoloniesTemperatureProvider extends TemperatureDataProvider {

    public MinecoloniesTemperatureProvider(PackOutput output, CompletableFuture<Provider> lookupProvider, ExistingFileHelper fileHelper) {
        super(ModIds.Minecolonies, output, lookupProvider, fileHelper);
    }

    @Override
    public void generate(Provider arg0, ExistingFileHelper arg1) {
        MinecoloniesConfig.santaHat.apply(this);
        MinecoloniesConfig.pirateSet.apply(this);
        MinecoloniesConfig.plateArmorSet.apply(this);
        GeneralConfig.tea.apply(this, "mint_tea");
        GeneralConfig.hotSoupTemperature.apply(this, 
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
        MinecoloniesConfig.ravioli.apply(this,
            "cheese_ravioli",
            "meat_ravioli",
            "veggie_ravioli",
            "pierogi"
        );
        MinecoloniesConfig.yogurt.apply(this,
            "yogurt",
            "yogurt_with_berries"
        );
    }
    
}
