package com.endlessxaura.lso_compatibilities.config.categories;

import com.endlessxaura.lso_compatibilities.config.utils.INamedTemperatureCategory;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;
import sfiomn.legendarysurvivaloverhaul.api.temperature.TemporaryModifierGroupEnum;

public class NamedConsumableTemperature extends ConsumableTemperature implements INamedTemperatureCategory {
    public String itemName;

    public NamedConsumableTemperature(String itemName, TemporaryModifierGroupEnum type, int level) {
        super(type, level);
        this.itemName = itemName;
    }


    public NamedConsumableTemperature(String itemName, TemporaryModifierGroupEnum type, int level, float duration) {
        super(type, level, duration);
        this.itemName = itemName;
    }

    @Override
    public void apply(TemperatureDataProvider provider) {
        apply(provider, itemName);
    }
    
}
