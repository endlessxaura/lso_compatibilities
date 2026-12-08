package com.endlessxaura.lso_compatibilities.config.categories;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

public class BiomeTemperature {
    public float temperature;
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
