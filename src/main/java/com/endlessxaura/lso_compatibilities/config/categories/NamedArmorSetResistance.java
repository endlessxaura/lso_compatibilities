package com.endlessxaura.lso_compatibilities.config.categories;

import com.endlessxaura.lso_compatibilities.config.utils.INamedTemperatureCategory;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

/*
    A category for the resistances an armor set defined by material, 
    e.g. material = zanite -> zanite_helmet, zanite_chestplate, zanite_leggings, and zanite_boots. 
*/
public class NamedArmorSetResistance extends ArmorSetResistance implements INamedTemperatureCategory {
    public String material;

    public NamedArmorSetResistance(String material, ItemResistance helmet, ItemResistance chestplate, ItemResistance leggings, ItemResistance boots) {
        super(helmet, chestplate, leggings, boots);
        this.material = material;
    }

    /*
        Applies the resistances across the armor set. Again, they must have standard Minecraft names.
    */
    public void apply(TemperatureDataProvider provider) {
        apply(provider, material);
    }
}