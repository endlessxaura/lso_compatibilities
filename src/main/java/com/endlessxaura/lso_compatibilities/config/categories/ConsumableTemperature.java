package com.endlessxaura.lso_compatibilities.config.categories;

import com.endlessxaura.lso_compatibilities.config.utils.ITemperatureCategory;

import sfiomn.legendarysurvivaloverhaul.api.data.builder.ITemperatureConsumableData;
import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;
import sfiomn.legendarysurvivaloverhaul.api.temperature.TemporaryModifierGroupEnum;

public class ConsumableTemperature implements ITemperatureCategory {
    public TemporaryModifierGroupEnum type;
    public int level;
    public float duration = 3600;

    public ConsumableTemperature(TemporaryModifierGroupEnum type, int level) {
        this.type = type;
        this.level = level;
    }

    public ConsumableTemperature(TemporaryModifierGroupEnum type, int level, float duration) {
        this.type = type;
        this.level = level;
        this.duration = duration;
    }

    @Override
    public void apply(TemperatureDataProvider provider, String... appliesTo) {
        for (String itemName : appliesTo) {
            ITemperatureConsumableData data = provider.temperatureConsumable(type).temperatureLevel(level).duration(3600);
            provider.consumable(itemName).addTemperature(data);
        }
    }
    
}
