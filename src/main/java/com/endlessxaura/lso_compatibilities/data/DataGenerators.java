package com.endlessxaura.lso_compatibilities.data;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.concurrent.CompletableFuture;

import com.endlessxaura.lso_compatibilities.LSOCompat;
import com.endlessxaura.lso_compatibilities.data.providers.*;

@EventBusSubscriber(modid = LSOCompat.MOD_ID)
public final class DataGenerators
{
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void gatherData(GatherDataEvent event)
    {
        DataGenerator gen = event.getGenerator();
        PackOutput packOutput = gen.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        if (lookupProvider != null) {
            gen.addProvider(event.includeServer(), new AetherTemperatureProvider(packOutput, lookupProvider, existingFileHelper));
            gen.addProvider(event.includeServer(), new DeepAetherTemperatureProvider(packOutput, lookupProvider, existingFileHelper));
            gen.addProvider(event.includeServer(), new LuckysArmorTemperatureProvider(packOutput, lookupProvider, existingFileHelper));
            gen.addProvider(event.includeServer(), new LuckysWardrobeTemperatureProvider(packOutput, lookupProvider, existingFileHelper));
            gen.addProvider(event.includeServer(), new TwilightForestTemperatureProvider(packOutput, lookupProvider, existingFileHelper));
        }
    }
}
