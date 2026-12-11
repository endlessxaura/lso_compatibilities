package com.endlessxaura.lso_compatibilities.config.categories;

import java.util.LinkedList;
import java.util.List;

import com.endlessxaura.lso_compatibilities.config.utils.ITemperatureCategory;

import sfiomn.legendarysurvivaloverhaul.api.data.builder.ITemperatureBlockData;
import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

/*
    A category for the temperature of a block at rest
*/
public class BlockTemperature implements ITemperatureCategory {
    public float temperature;
    public List<State> states = new LinkedList<State>();

    public BlockTemperature(float temperature) {
        this.temperature = temperature;
    }

    public BlockTemperature withState(String name, String value, float temperature) {
        this.states.add(new State(name, value,temperature));
        return this;
    }

    public void apply(TemperatureDataProvider provider, String ... blockNames) {
        if (temperature != 0) {
            for (int i = 0; i < blockNames.length; i++) {
                provider.block(blockNames[i]).addTemperature(provider.temperatureBlock(temperature));
            }
        }
        for (State state: states) {
            for (String blockName : blockNames) {
                ITemperatureBlockData stateData = provider.temperatureBlock(state.temperature);
                stateData.addProperty(state.name, state.value);
                provider.block(blockName).addTemperature(stateData);
            }
        }
    }

    public static class State {
        public String name;
        public String value;
        public float temperature;

        public State(String stateName, String stateValue, float temperature) {
            this.name = stateName;
            this.value = stateValue;
            this.temperature = temperature;
        }
    }
}