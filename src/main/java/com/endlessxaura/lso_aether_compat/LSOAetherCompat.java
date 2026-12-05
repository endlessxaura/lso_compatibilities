package com.endlessxaura.lso_aether_compat;

import com.endlessxaura.lso_aether_compat.config.LSOAetherCompatConfig;

import dev.toma.configuration.Configuration;
import dev.toma.configuration.config.ConfigHolder;
import dev.toma.configuration.config.format.ConfigFormats;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

/**
 * The main file for this mod, which serves as the entry point for NeoForge
 */
@Mod(LSOAetherCompat.MOD_ID)
public class LSOAetherCompat {
    public static final String MOD_ID = "lso_aether_compat";
    public static LSOAetherCompatConfig Config; 

    public LSOAetherCompat(IEventBus modEventBus, ModContainer modContainer) {
        ConfigHolder<LSOAetherCompatConfig> configHolder = Configuration.registerConfig(LSOAetherCompatConfig.class, ConfigFormats.YAML);
        Config = configHolder.getConfigInstance();
    }
}
