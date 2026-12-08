package com.endlessxaura.lso_compatibilities.config.categories;

import com.endlessxaura.lso_compatibilities.config.utils.INamedTemperatureCategory;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

public class NamedBiomeTemperature extends BiomeTemperature implements INamedTemperatureCategory {
    public String biomeName;

    public NamedBiomeTemperature(String biomeName, float temperature) {
        super(temperature);
        this.biomeName = biomeName;
    }

    public void apply(TemperatureDataProvider provider) {
        apply(provider, biomeName);
    }
}
