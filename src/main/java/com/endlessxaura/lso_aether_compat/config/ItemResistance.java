package com.endlessxaura.lso_aether_compat.config;

import dev.toma.configuration.config.Configurable;
import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

public class ItemResistance {
    @Configurable
    public float cold;

    @Configurable 
    public float heat;

    public ItemResistance(float cold, float heat) {
        this.cold = cold;
        this.heat = heat;
    }

    public void apply(TemperatureDataProvider provider, String itemName) {
        if (heat == cold) {
            provider.item(itemName).thermalResistance(cold);
        } else {
            provider.item(itemName).coldResistance(cold);
            provider.item(itemName).heatResistance(heat);
        }
    }
}