package com.endlessxaura.lso_compatibilities.config.categories;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

/*
    A category for the temperature of a block in a given state
*/
public class BlockStateTemperature extends BlockTemperature {
    public String stateName;
    public String stateValue;

    public BlockStateTemperature(float temperature, String stateName, String stateValue) {
        super(temperature);
        this.stateName = stateName;
        this.stateValue = stateValue;
    }

    @Override 
    public void apply(TemperatureDataProvider provider, String blockName) {
        provider.block(blockName).addTemperature(provider.temperatureBlock(temperature).addProperty(stateName, stateValue));
    }
}
