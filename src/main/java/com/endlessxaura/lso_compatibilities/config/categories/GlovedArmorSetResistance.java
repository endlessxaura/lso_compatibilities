package com.endlessxaura.lso_compatibilities.config.categories;

import com.endlessxaura.lso_compatibilities.config.utils.INamedTemperatureCategory;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

public class GlovedArmorSetResistance extends ArmorSetResistance implements INamedTemperatureCategory  {
    public ItemResistance gloves;

    public GlovedArmorSetResistance(String material, ItemResistance helmet, ItemResistance chestplate, ItemResistance leggings, ItemResistance boots, ItemResistance gloves) {
        super(material, helmet, chestplate, leggings, boots);
        this.gloves = gloves;
    }

    @Override 
    public void apply(TemperatureDataProvider provider) {
        super.apply(provider);
        gloves.apply(provider, material + "_gloves");
    }
}
