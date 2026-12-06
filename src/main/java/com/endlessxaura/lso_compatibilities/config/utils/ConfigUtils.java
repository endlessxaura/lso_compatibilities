package com.endlessxaura.lso_compatibilities.config.utils;

import dev.toma.configuration.Configuration;
import dev.toma.configuration.config.ConfigHolder;
import dev.toma.configuration.config.format.ConfigFormats;
import net.neoforged.fml.ModList;

public final class ConfigUtils {
    
    /** 
     * Conditionally loads the config, so long as the mod is present
     * @param config A configuration class with an @Config annnotation
     * @param modId The modId that the configuration loads upon
     * @return the configuration instance, if one is created
     */
    public static <T> T loadConfig(Class<T> config, String modId) {
        if (ModList.get().isLoaded(modId)) {
            ConfigHolder<T> configHolder = Configuration.registerConfig(config, ConfigFormats.YAML);
            return configHolder.getConfigInstance();
        } else {
            return null;
        }
    }
}