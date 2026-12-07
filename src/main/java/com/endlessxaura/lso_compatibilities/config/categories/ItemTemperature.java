package com.endlessxaura.lso_compatibilities.config.categories;

import dev.toma.configuration.config.Configurable;
import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

/*
    A category for an item's temperature when held
*/
public class ItemTemperature {
    @Configurable 
    public float temperature;

    public ItemTemperature(float temperature) {
        this.temperature = temperature;
    }

    public void apply(TemperatureDataProvider provider, String itemName) {
        if (temperature != 0) {
            provider.item(itemName).temperature(temperature);
        }
    }
}
