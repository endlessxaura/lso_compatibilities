package com.endlessxaura.lso_compatibilities.config.categories;

import com.endlessxaura.lso_compatibilities.config.utils.ITemperatureCategory;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

/*
    A category for an item's temperature when held
*/
public class ItemTemperature implements ITemperatureCategory {
    public float temperature;

    public ItemTemperature(float temperature) {
        this.temperature = temperature;
    }

    public void apply(TemperatureDataProvider provider, String ... itemNames) {
        for (String itemName : itemNames) {
            if (temperature != 0) {
                provider.item(itemName).temperature(temperature);
            }
        }
    }
}
