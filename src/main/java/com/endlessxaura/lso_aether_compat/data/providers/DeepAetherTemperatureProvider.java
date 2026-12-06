package com.endlessxaura.lso_aether_compat.data.providers;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

import javax.annotation.Nonnull;

import com.endlessxaura.lso_aether_compat.LSOAetherCompat;
import com.endlessxaura.lso_aether_compat.ModIds;

public class DeepAetherTemperatureProvider extends ConditionalTemperatureDataProvider {

    public DeepAetherTemperatureProvider(PackOutput output, @Nonnull CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper fileHelper) {
        super(ModIds.DeepAether, output, lookupProvider, fileHelper);
    }

    @Override
    public void generate(HolderLookup.Provider provider, ExistingFileHelper existingFileHelper) {
        if (!LSOAetherCompat.DeepAetherConfig.enabled) {
            return;
        }

        // Held
        LSOAetherCompat.DeepAetherConfig.sunCoreTemp.apply(this);
        LSOAetherCompat.DeepAetherConfig.afterburnerTemp.apply(this);

        // Armor
        LSOAetherCompat.DeepAetherConfig.skyjadeArmorResistances.apply(this);
        LSOAetherCompat.DeepAetherConfig.stratusArmorResistances.apply(this);
        LSOAetherCompat.DeepAetherConfig.stormforgedArmorResistances.apply(this);
    }
}
