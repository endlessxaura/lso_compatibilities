package com.endlessxaura.lso_compatibilities.config.categories;

import dev.toma.configuration.config.Configurable;
import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

/*
    A category for the resistances on any given item
*/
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
            if (heat != 0) {
                provider.item(itemName).thermalResistance(cold);
            }
        } else {
            if (cold != 0) {
                provider.item(itemName).coldResistance(cold);
            }
            if (heat != 0) {
                provider.item(itemName).heatResistance(heat);
            }
        }
    }
}