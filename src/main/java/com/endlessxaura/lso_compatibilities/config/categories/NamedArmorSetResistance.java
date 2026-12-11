package com.endlessxaura.lso_compatibilities.config.categories;

import com.endlessxaura.lso_compatibilities.config.utils.INamedTemperatureCategory;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

/*
    A category for the resistances an armor set defined by material, 
    e.g. material = zanite -> zanite_helmet, zanite_chestplate, zanite_leggings, and zanite_boots. 
*/
public class NamedArmorSetResistance extends ArmorSetResistance implements INamedTemperatureCategory {
    private String material;

    public NamedArmorSetResistance(String material) {
        super();
        this.material = material;
    }

    public NamedArmorSetResistance withPiece(String name, float cold, float heat) {
        super.withPiece(name, cold, heat);
        return this;
    }

    /*
        Returns the material for this armor set
    */
    public String getMaterial() {
        return material;
    }

    /*
        Applies the resistances across the armor set. Again, they must have standard Minecraft names.
    */
    public void apply(TemperatureDataProvider provider) {
        apply(provider, material);
    }
}