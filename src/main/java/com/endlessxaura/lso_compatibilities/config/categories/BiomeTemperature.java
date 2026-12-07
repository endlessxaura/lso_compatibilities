package com.endlessxaura.lso_compatibilities.config.categories;

import dev.toma.configuration.config.Configurable;
import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

public class BiomeTemperature {
    @Configurable
    public float temperature;

    @Configurable 
    public boolean isDry = false;

    public BiomeTemperature(float temperature) {
        this.temperature = temperature;
    }

    public void apply(TemperatureDataProvider provider, String biomeName) {
        if (temperature != 0) {
            provider.biome(biomeName).temperature(temperature).isDry(isDry);
        }
    }
}
