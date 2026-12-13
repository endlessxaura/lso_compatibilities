package com.endlessxaura.lso_compatibilities.data;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.concurrent.CompletableFuture;

import com.endlessxaura.lso_compatibilities.LSOCompat;
import com.endlessxaura.lso_compatibilities.data.providers.temperature.AetherTemperatureProvider;
import com.endlessxaura.lso_compatibilities.data.providers.temperature.DeepAetherTemperatureProvider;
import com.endlessxaura.lso_compatibilities.data.providers.temperature.EverythingCopperProvider;
import com.endlessxaura.lso_compatibilities.data.providers.temperature.HexaliaTemperatureProvider;
import com.endlessxaura.lso_compatibilities.data.providers.temperature.ImmersiveArmorsTemperatureProvider;
import com.endlessxaura.lso_compatibilities.data.providers.temperature.LuckysArmorTemperatureProvider;
import com.endlessxaura.lso_compatibilities.data.providers.temperature.LuckysWardrobeTemperatureProvider;
import com.endlessxaura.lso_compatibilities.data.providers.temperature.MinecoloniesTemperatureProvider;
import com.endlessxaura.lso_compatibilities.data.providers.temperature.TwilightForestTemperatureProvider;
import com.endlessxaura.lso_compatibilities.data.providers.thirst.AetherThirstProvider;
import com.endlessxaura.lso_compatibilities.data.providers.thirst.DeepAetherThirstProvider;
import com.endlessxaura.lso_compatibilities.data.providers.thirst.HexaliaThirstProvider;
import com.endlessxaura.lso_compatibilities.data.providers.thirst.MinecoloniesThirstProvider;
import com.endlessxaura.lso_compatibilities.data.providers.thirst.TwilightForestThirstProvider;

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
            DataProvider[] providers = new DataProvider[] {
                new AetherTemperatureProvider(packOutput, lookupProvider, existingFileHelper),
                new AetherThirstProvider(packOutput, lookupProvider, existingFileHelper),
                new DeepAetherTemperatureProvider(packOutput, lookupProvider, existingFileHelper),
                new DeepAetherThirstProvider(packOutput, lookupProvider, existingFileHelper),
                new LuckysArmorTemperatureProvider(packOutput, lookupProvider, existingFileHelper),
                new LuckysWardrobeTemperatureProvider(packOutput, lookupProvider, existingFileHelper),
                new TwilightForestTemperatureProvider(packOutput, lookupProvider, existingFileHelper),
                new TwilightForestThirstProvider(packOutput, lookupProvider, existingFileHelper),
                new EverythingCopperProvider(packOutput, lookupProvider, existingFileHelper),
                new HexaliaTemperatureProvider(packOutput, lookupProvider, existingFileHelper),
                new HexaliaThirstProvider(packOutput, lookupProvider, existingFileHelper),
                new MinecoloniesTemperatureProvider(packOutput, lookupProvider, existingFileHelper),
                new MinecoloniesThirstProvider(packOutput, lookupProvider, existingFileHelper),
                new ImmersiveArmorsTemperatureProvider(packOutput, lookupProvider, existingFileHelper)
            };
            for (DataProvider provider : providers) {
                if (provider != null) {
                    gen.addProvider(event.includeServer(), provider);
                }
            }
        }
    }
}
