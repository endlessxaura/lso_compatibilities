package com.endlessxaura.lso_compatibilities.config.categories;

import com.endlessxaura.lso_compatibilities.config.utils.ITemperatureCategory;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

/*
    A category for the resistances an armor set defined by material, 
    e.g. material = zanite -> zanite_helmet, zanite_chestplate, zanite_leggings, and zanite_boots. 
*/
public class ArmorSetResistance implements ITemperatureCategory {
    public ItemResistance helmet;
    public ItemResistance chestplate;
    public ItemResistance leggings;
    public ItemResistance boots;

    public ArmorSetResistance(ItemResistance helmet, ItemResistance chestplate, ItemResistance leggings, ItemResistance boots) {
        this.helmet = helmet;
        this.chestplate = chestplate;
        this.leggings = leggings;
        this.boots = boots;
    }

    /*
        Applies the resistances across the armor set. Again, they must have standard Minecraft names.
    */
    public void apply(TemperatureDataProvider provider, String... materials) {
        for (String material : materials) {
            helmet.apply(provider, material + "_helmet");
            chestplate.apply(provider, material + "_chestplate");
            leggings.apply(provider, material + "_leggings");
            boots.apply(provider, material + "_boots");
        }
    }
}