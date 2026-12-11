package com.endlessxaura.lso_compatibilities.config.categories;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

/*
    A category for an armor set that has gloves
*/
public class GlovedArmorSetResistance extends ArmorSetResistance {
    public ItemResistance gloves;

    public GlovedArmorSetResistance(ItemResistance helmet, ItemResistance chestplate, ItemResistance leggings, ItemResistance boots, ItemResistance gloves) {
        super(helmet, chestplate, leggings, boots);
        this.gloves = gloves;
    }

    @Override 
    public void apply(TemperatureDataProvider provider, String... materials) {
        super.apply(provider, materials);
        for (String material : materials) {
            gloves.apply(provider, material + "_gloves");
        }
    }
}
