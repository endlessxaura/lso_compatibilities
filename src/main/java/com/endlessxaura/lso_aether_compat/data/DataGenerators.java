package com.endlessxaura.lso_aether_compat.data;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import com.endlessxaura.lso_aether_compat.LSOAetherCompat;
import com.endlessxaura.lso_aether_compat.data.providers.*;

import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = LSOAetherCompat.MOD_ID)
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
        }
    }
}
