package com.endlessxaura.lso_compatibilities.config.categories;

import com.endlessxaura.lso_compatibilities.config.utils.ITemperatureCategory;

import sfiomn.legendarysurvivaloverhaul.api.data.builder.ITemperatureBlockData;
import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

/*
    A category for the temperature of a block at rest
*/
public class BlockTemperature implements ITemperatureCategory {
    public float temperature;
    public String[] states = new String[0];

    public BlockTemperature(float temperature) {
        this.temperature = temperature;
    }

    public BlockTemperature(float temperature, String[] states) {
        this.temperature = temperature;
        this.states = states;
    }

    public void apply(TemperatureDataProvider provider, String blockName) {
        if (temperature != 0) {
            provider.block(blockName).addTemperature(provider.temperatureBlock(temperature));
        }
        for (int i = 0; i < states.length; i++) {
            String[] state = states[i].split(",");
            ITemperatureBlockData stateData = provider.temperatureBlock(Float.parseFloat(state[2]));
            stateData.addProperty(state[0], state[1]);
            provider.block(blockName).addTemperature(stateData);
        }
    }

    public void apply(TemperatureDataProvider provider, String ... blockNames) {
        if (temperature != 0) {
            for (int i = 0; i < blockNames.length; i++) {
                provider.block(blockNames[i]).addTemperature(provider.temperatureBlock(temperature));
            }
        }
        for (int i = 0; i < states.length; i++) {
            for (int j = 0; i < blockNames.length; i++) {
                String[] state = states[i].split(",");
                float value = Float.parseFloat(state[2]);
                if (value != 0) {
                    ITemperatureBlockData stateData = provider.temperatureBlock(Float.parseFloat(state[2]));
                    stateData.addProperty(state[0], state[1]);
                    provider.block(blockNames[j]).addTemperature(stateData);
                }
            }
        }
    }
}