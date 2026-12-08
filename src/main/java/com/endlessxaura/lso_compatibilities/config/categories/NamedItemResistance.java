package com.endlessxaura.lso_compatibilities.config.categories;

import com.endlessxaura.lso_compatibilities.config.utils.INamedTemperatureCategory;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

/*
    A category for the resistances on a specific, named item's resistances
*/
public class NamedItemResistance extends ItemResistance implements INamedTemperatureCategory  {
    public String itemName;

    public NamedItemResistance(String itemName, float cold, float heat) {
        super(cold, heat);
        this.itemName = itemName;
    }

    public void apply(TemperatureDataProvider provider) {
        super.apply(provider, itemName);
    }
}