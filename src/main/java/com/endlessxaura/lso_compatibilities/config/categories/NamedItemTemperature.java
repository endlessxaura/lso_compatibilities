package com.endlessxaura.lso_compatibilities.config.categories;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

public class NamedItemTemperature extends ItemTemperature {
    public String itemName;

    public NamedItemTemperature(String itemName, float temperature) {
        super(temperature);
        this.itemName = itemName;
    }

    public void apply(TemperatureDataProvider provider) {
        apply(provider, itemName);
    }
}
