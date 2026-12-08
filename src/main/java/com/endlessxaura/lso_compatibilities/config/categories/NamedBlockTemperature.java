package com.endlessxaura.lso_compatibilities.config.categories;

import com.endlessxaura.lso_compatibilities.config.utils.INamedTemperatureCategory;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

/*
    A cateogry for the block temperature on a specific, named block
*/
public class NamedBlockTemperature extends BlockTemperature implements INamedTemperatureCategory {
    public String blockName;

    public NamedBlockTemperature(String blockName, float temperature) {
        super(temperature);
        this.blockName = blockName;
    }

    public NamedBlockTemperature(String blockName, float temperature, String[] states) {
        super(temperature, states);
        this.blockName = blockName;
    }

    public void apply(TemperatureDataProvider provider) {
        apply(provider, blockName);
    }
}
