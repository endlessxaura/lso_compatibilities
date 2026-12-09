package com.endlessxaura.lso_compatibilities.config.categories;

import com.endlessxaura.lso_compatibilities.config.utils.ITemperatureCategory;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

/*
    A category for the resistances on any given item
*/
public class ItemResistance implements ITemperatureCategory {
    public float cold;
    public float heat;

    public ItemResistance(float cold, float heat) {
        this.cold = cold;
        this.heat = heat;
    }

    public void apply(TemperatureDataProvider provider, String ... itemNames) {
        for (String itemName : itemNames) {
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
}