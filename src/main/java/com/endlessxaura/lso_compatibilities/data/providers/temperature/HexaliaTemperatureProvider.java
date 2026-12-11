package com.endlessxaura.lso_compatibilities.data.providers.temperature;

import java.util.concurrent.CompletableFuture;

import com.endlessxaura.lso_compatibilities.ModIds;
import com.endlessxaura.lso_compatibilities.config.GeneralConfig;
import com.endlessxaura.lso_compatibilities.config.HexaliaConfig;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

public class HexaliaTemperatureProvider extends TemperatureDataProvider {

    public HexaliaTemperatureProvider(PackOutput output, CompletableFuture<Provider> lookupProvider, ExistingFileHelper fileHelper) {
        super(ModIds.Hexalia, output, lookupProvider, fileHelper);
    }

    @Override
    public void generate(Provider arg0, ExistingFileHelper arg1) {
        HexaliaConfig.chillberryTemp.apply(this);
        HexaliaConfig.chillberryPieTemp.apply(this);
        GeneralConfig.hotSoupTemperature.apply(this, "mandrake_stew");
        HexaliaConfig.ghostveil.apply(this);
        HexaliaConfig.bogshadeBoots.apply(this);
        HexaliaConfig.silkweaveArmor.apply(this);
        HexaliaConfig.bloomwrapArmor.apply(this);
        HexaliaConfig.moonweaveArmor.apply(this);
        HexaliaConfig.censer.apply(this);
        HexaliaConfig.smallCauldron.apply(this);
        HexaliaConfig.candleSkull.apply(this);
        HexaliaConfig.witherCandleSkull.apply(this);
    }
}
