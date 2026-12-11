package com.endlessxaura.lso_compatibilities.data.providers.thirst;

import java.util.concurrent.CompletableFuture;

import com.endlessxaura.lso_compatibilities.ModIds;
import com.endlessxaura.lso_compatibilities.config.GeneralConfig;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import sfiomn.legendarysurvivaloverhaul.api.data.providers.ThirstDataProvider;

public class HexaliaThirstProvider extends ThirstDataProvider {

    public HexaliaThirstProvider(PackOutput output, CompletableFuture<Provider> lookupProvider, ExistingFileHelper fileHelper) {
        super(ModIds.Hexalia, output, lookupProvider, fileHelper);
    }

    @Override
    public void generate(Provider arg0, ExistingFileHelper arg1) {
        GeneralConfig.fruitThirst.apply(this, "chillberries", "galeberries", "sunfire_tomato");
        GeneralConfig.soupThirst.apply(this, "mandrake_stew");
        GeneralConfig.potionThirst.apply(this, 
            "brew_of_spikeskin",
            "brew_of_bloodlust",
            "brew_of_slimewalker",
            "brew_of_homestead",
            "brew_of_siphon",
            "brew_of_daybloom",
            "brew_of_gravebloom",
            "brew_of_arachnid_grace",
            "brew_of_hollow_silence"
        );
    }
    
}
