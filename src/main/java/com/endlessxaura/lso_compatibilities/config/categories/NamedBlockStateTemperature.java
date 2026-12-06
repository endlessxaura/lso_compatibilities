package com.endlessxaura.lso_compatibilities.config.categories;

import dev.toma.configuration.config.Configurable;
import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

/*
    A cateogry for the block temperature on a specific, named block in a given state
*/
public class NamedBlockStateTemperature extends BlockStateTemperature {
    @Configurable
    public String blockName;

    public NamedBlockStateTemperature(String blockName, float temperature, String stateName, String stateValue) {
        super(temperature, stateName, stateValue);
        this.blockName = blockName;
    }

    public void apply(TemperatureDataProvider provider) {
        apply(provider, blockName);
    }
}
