package com.endlessxaura.lso_aether_compat.config;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

public class NamedItemResistance extends ItemResistance {
    public String itemName;

    public NamedItemResistance(String itemName, float cold, float heat) {
        super(cold, heat);
        this.itemName = itemName;
    }

    public void apply(TemperatureDataProvider provider) {
        super.apply(provider, itemName);
    }
}