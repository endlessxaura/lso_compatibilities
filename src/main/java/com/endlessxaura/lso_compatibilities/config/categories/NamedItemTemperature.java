package com.endlessxaura.lso_compatibilities.config.categories;

import com.endlessxaura.lso_compatibilities.config.utils.INamedTemperatureCategory;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

/*
    A category for the resistances on a specific, named item's temperature when held
*/
public class NamedItemTemperature extends ItemTemperature implements INamedTemperatureCategory  {
    public String itemName;

    public NamedItemTemperature(String itemName, float temperature) {
        super(temperature);
        this.itemName = itemName;
    }

    public void apply(TemperatureDataProvider provider) {
        apply(provider, itemName);
    }
}
