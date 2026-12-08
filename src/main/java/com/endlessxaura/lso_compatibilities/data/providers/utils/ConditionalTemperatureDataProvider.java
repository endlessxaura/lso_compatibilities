package com.endlessxaura.lso_compatibilities.data.providers.utils;

import java.util.concurrent.CompletableFuture;

import javax.annotation.Nonnull;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.PackOutput;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

/*
    This creates temperature data if and only if the modId provided is actually loaded. Otherwise, it skips the data creation.
*/
public abstract class ConditionalTemperatureDataProvider extends TemperatureDataProvider {
    private String modId;

    @Nonnull
    private CompletableFuture<HolderLookup.Provider> lookupProvider;

    public ConditionalTemperatureDataProvider(String modId, PackOutput output, @Nonnull CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper fileHelper) {
        super(modId, output, lookupProvider, fileHelper);
        this.modId = modId;
        this.lookupProvider = lookupProvider;
    }

    @Override
    @Nonnull
    public CompletableFuture<?> run(@Nonnull CachedOutput pOutput) {
        if (ModList.get().isLoaded(modId)) {
            return super.run(pOutput);
        } else {
            return lookupProvider;
        }
    }
}