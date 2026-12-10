package com.endlessxaura.lso_compatibilities.config.categories;

import com.endlessxaura.lso_compatibilities.config.utils.INamedTemperatureCategory;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

/*
    A category for a specific, named biome's temperature when you're in it
*/
public class NamedBiomeTemperature extends BiomeTemperature implements INamedTemperatureCategory {
    public String biomeName;

    public NamedBiomeTemperature(String biomeName, float temperature) {
        super(temperature);
        this.biomeName = biomeName;
    }

    public NamedBiomeTemperature(String biomeName, float temperature, boolean isDry) {
        super(temperature);
        this.biomeName = biomeName;
    }

    public void apply(TemperatureDataProvider provider) {
        apply(provider, biomeName);
    }
}
