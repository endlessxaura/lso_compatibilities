package com.endlessxaura.lso_compatibilities.config.categories;

import com.endlessxaura.lso_compatibilities.config.utils.INamedTemperatureCategory;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

/*
    A category for a specific, named dimension's temperature when you're in it
*/
public class NamedDimensionTemperature extends DimensionTemperature implements INamedTemperatureCategory {
    public String dimensionName;

    public NamedDimensionTemperature(String dimensionName, float temperature) {
        super(temperature);
        this.dimensionName = dimensionName;
    }

    public void apply(TemperatureDataProvider provider) {
        super.apply(provider, dimensionName);
    }
}
