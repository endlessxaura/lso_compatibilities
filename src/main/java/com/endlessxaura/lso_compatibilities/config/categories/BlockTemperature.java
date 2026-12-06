package com.endlessxaura.lso_compatibilities.config.categories;

import dev.toma.configuration.config.Configurable;
import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

/*
    A category for the temperature of a block at rest
*/
public class BlockTemperature {
    @Configurable
    public float temperature;

    public BlockTemperature(float temperature) {
        this.temperature = temperature;
    }

    public void apply(TemperatureDataProvider provider, String blockName) {
        if (temperature != 0) {
            provider.block(blockName).addTemperature(provider.temperatureBlock(temperature));
        }
    }
}