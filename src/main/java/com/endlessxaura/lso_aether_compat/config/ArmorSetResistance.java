package com.endlessxaura.lso_aether_compat.config;

import dev.toma.configuration.config.Configurable;
import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

public class ArmorSetResistance {
    public String material;

    @Configurable
    public ItemResistance helmet;

    @Configurable
    public ItemResistance chestplate;

    @Configurable
    public ItemResistance leggings;

    @Configurable
    public ItemResistance boots;

    @Configurable
    public ItemResistance gloves;

    public ArmorSetResistance(String material, ItemResistance helmet, ItemResistance chestplate, ItemResistance leggings, ItemResistance boots) {
        this.material = material;
        this.helmet = helmet;
        this.chestplate = chestplate;
        this.leggings = leggings;
        this.boots = boots;
    }

    public ArmorSetResistance(String material, ItemResistance helmet, ItemResistance chestplate, ItemResistance leggings, ItemResistance boots, ItemResistance gloves) {
        this.material = material;
        this.helmet = helmet;
        this.chestplate = chestplate;
        this.leggings = leggings;
        this.boots = boots;
        this.gloves = gloves;
    }

    public void apply(TemperatureDataProvider provider) {
        helmet.apply(provider, material + "_helmet");
        chestplate.apply(provider, material + "_chestplate");
        leggings.apply(provider, material + "_leggings");
        boots.apply(provider, material + "_boots");
        if (gloves != null) {
            gloves.apply(provider, material + "_gloves");
        }
    }
}