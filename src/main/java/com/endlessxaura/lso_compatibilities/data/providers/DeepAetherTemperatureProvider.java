package com.endlessxaura.lso_compatibilities.data.providers;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

import javax.annotation.Nonnull;

import com.endlessxaura.lso_compatibilities.ModIds;
import com.endlessxaura.lso_compatibilities.config.DeepAetherConfig;

public class DeepAetherTemperatureProvider extends ConditionalTemperatureDataProvider {

    public DeepAetherTemperatureProvider(PackOutput output, @Nonnull CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper fileHelper) {
        super(ModIds.DeepAether, output, lookupProvider, fileHelper);
    }

    @Override
    public void generate(HolderLookup.Provider provider, ExistingFileHelper existingFileHelper) {
        if (!DeepAetherConfig.get().enabled) {
            return;
        }

        // Held
        DeepAetherConfig.get().sunCoreTemp.apply(this);
        DeepAetherConfig.get().afterburnerTemp.apply(this);

        // Armor
        DeepAetherConfig.get().skyjadeArmorResistances.apply(this);
        DeepAetherConfig.get().stratusArmorResistances.apply(this);
        DeepAetherConfig.get().stormforgedArmorResistances.apply(this);

        // Curios
        DeepAetherConfig.get().cloudCapeResistance.apply(this);
    }
}
