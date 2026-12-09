package com.endlessxaura.lso_compatibilities.config.categories;

import com.endlessxaura.lso_compatibilities.config.utils.ITemperatureCategory;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

/*
    A category for a biome's temperature when you're in it
*/
public class BiomeTemperature implements ITemperatureCategory {
    public float temperature;
    public boolean isDry = false;

    public BiomeTemperature(float temperature) {
        this.temperature = temperature;
    }

    public void apply(TemperatureDataProvider provider, String ... biomeNames) {
        for (String biomeName : biomeNames) {
            if (temperature != 0) {
                provider.biome(biomeName).temperature(temperature).isDry(isDry);
            }
        }
    }
}
