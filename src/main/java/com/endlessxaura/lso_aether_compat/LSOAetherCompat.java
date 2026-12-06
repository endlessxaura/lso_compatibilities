package com.endlessxaura.lso_aether_compat;

import java.lang.reflect.Type;
import java.util.Map;

import com.endlessxaura.lso_aether_compat.config.LSOAetherCompatConfig;
import com.endlessxaura.lso_aether_compat.config.LSODeepAetherCompatConfig;

import dev.toma.configuration.Configuration;
import dev.toma.configuration.config.ConfigHolder;
import dev.toma.configuration.config.format.ConfigFormats;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;

/**
 * The main file for this mod, which serves as the entry point for NeoForge
 */
@Mod(LSOAetherCompat.MOD_ID)
public class LSOAetherCompat {
    public static final String MOD_ID = "lso_aether_compat";
    public static LSOAetherCompatConfig AetherConfig;
    public static LSODeepAetherCompatConfig DeepAetherConfig;

    public LSOAetherCompat(IEventBus modEventBus, ModContainer modContainer) {
        AetherConfig = loadConfig(LSOAetherCompatConfig.class, ModIds.Aether);
        DeepAetherConfig = loadConfig(LSODeepAetherCompatConfig.class, ModIds.DeepAether);
    }

    /*
        Conditionally loads the config, so long as the mod is present
    */
    public <T> T loadConfig(Class<T> config, String modId) {
        if (ModList.get().isLoaded(modId)) {
            ConfigHolder<T> configHolder = Configuration.registerConfig(config, ConfigFormats.YAML);
            return configHolder.getConfigInstance();
        } else {
            return null;
        }
    }
}
