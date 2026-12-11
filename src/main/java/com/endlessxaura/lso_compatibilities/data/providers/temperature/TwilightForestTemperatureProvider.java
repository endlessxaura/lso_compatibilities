package com.endlessxaura.lso_compatibilities.data.providers.temperature;

import java.util.concurrent.CompletableFuture;

import com.endlessxaura.lso_compatibilities.ModIds;
import com.endlessxaura.lso_compatibilities.config.GeneralConfig;
import com.endlessxaura.lso_compatibilities.config.TwilightForestConfig;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

public class TwilightForestTemperatureProvider extends TemperatureDataProvider {

    public TwilightForestTemperatureProvider(PackOutput output, CompletableFuture<Provider> lookupProvider, ExistingFileHelper fileHelper) {
        super(ModIds.TwilightForest, output, lookupProvider, fileHelper);
    }

    @Override
    public void generate(Provider arg0, ExistingFileHelper arg1) {
        TwilightForestConfig config = new TwilightForestConfig();

        // Armor
        config.ironwoodSet.apply(this);
        config.steeleafSet.apply(this);
        config.knightmetalSet.apply(this);
        config.fierySet.apply(this);
        GeneralConfig.Armor.snow.apply(this, "arctic");
        GeneralConfig.Armor.snow.apply(this, "yeti");
        config.phantomSet.apply(this);
        config.nagaSet.apply(this);
        config.mysticCrown.apply(this);
        config.travellersSet.apply(this);

        // Blocks
        config.smoker.apply(this);
        config.encasedSmoker.apply(this);
        config.firejet.apply(this);
        config.encasedFirejet.apply(this);
        config.fieryBlock.apply(this);

        // Consumables
        GeneralConfig.hotSoupTemperature.apply(this, "moss_soup");
    }
    
}
