package com.endlessxaura.lso_compatibilities.config.categories;

import com.endlessxaura.lso_compatibilities.config.utils.ITemperatureCategory;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

/*
    A category for a dimension's temperature when you're in it
*/
public class DimensionTemperature implements ITemperatureCategory {
    public float temperature;

    public DimensionTemperature(float temperature) {
        this.temperature = temperature;
    }

    public void apply(TemperatureDataProvider provider, String ... dimensionNames) {
        for (String dimensionName : dimensionNames) {
            if (temperature != 0) {
                provider.dimension(dimensionName).temperature(temperature);
            }
        }
    }
}
