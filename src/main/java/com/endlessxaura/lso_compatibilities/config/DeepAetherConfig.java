package com.endlessxaura.lso_compatibilities.config;

import com.endlessxaura.lso_compatibilities.StandardNames;
import com.endlessxaura.lso_compatibilities.config.categories.NamedArmorSetResistance;
import com.endlessxaura.lso_compatibilities.config.categories.NamedBiomeTemperature;
import com.endlessxaura.lso_compatibilities.config.categories.NamedItemResistance;

/*
    Provides compatibility between LSO and Deep Aether
*/
public class DeepAetherConfig {
    public boolean enabled = true;
    public NamedBiomeTemperature cloudBiome = new NamedBiomeTemperature("cloud", .5f, false);
    public NamedBiomeTemperature goldenHeightsBiome = new NamedBiomeTemperature("golden_heights", .95f, false);
    public NamedBiomeTemperature goldenGroveBiome = new NamedBiomeTemperature("golden_grove", .95f, false);
    public NamedArmorSetResistance skyjadeArmorResistances = new NamedArmorSetResistance("skyjade")
        .withPiece(StandardNames.Helmet, .5f, 0)
        .withPiece(StandardNames.Chestplate, 1f, 0)
        .withPiece(StandardNames.Leggings, 1f, 0)
        .withPiece(StandardNames.Boots, .5f, 0)
        .withPiece(StandardNames.Gloves, .25f, 0);
    public NamedArmorSetResistance stratusArmorResistances = new NamedArmorSetResistance("stratus")
        .withPiece(StandardNames.Helmet, 1f, 0.5f)
        .withPiece(StandardNames.Chestplate, 2f, 1f)
        .withPiece(StandardNames.Leggings, 2f, 1f)
        .withPiece(StandardNames.Boots, 1f, 0.5f)
        .withPiece(StandardNames.Gloves, .5f, 0.25f);
    public NamedArmorSetResistance stormforgedArmorResistances = new NamedArmorSetResistance("stormforged")
        .withPiece(StandardNames.Helmet, .5f, 0.5f)
        .withPiece(StandardNames.Chestplate, 1.5f, 1.5f)
        .withPiece(StandardNames.Leggings, 1f, 1f)
        .withPiece(StandardNames.Boots, 0.5f, 0.5f)
        .withPiece(StandardNames.Gloves, 0.25f, 0.25f);
    public NamedItemResistance sunCoreTemp = new NamedItemResistance("sun_core", 0, 2f);
    public NamedItemResistance afterburnerTemp = new NamedItemResistance("afterburner", 0, 2f);
    public NamedItemResistance cloudCapeResistance = new NamedItemResistance("cloud_cape", 0.5f, 0.5f);
}
