package com.endlessxaura.lso_compatibilities.config.categories;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

public class NamedBiomeTemperature extends BiomeTemperature {
    public String biomeName;

    public NamedBiomeTemperature(String biomeName, float temperature) {
        super(temperature);
        this.biomeName = biomeName;
    }

    public void apply(TemperatureDataProvider provider) {
        apply(provider, biomeName);
    }
}
