package com.endlessxaura.lso_compatibilities.config;

import com.endlessxaura.lso_compatibilities.config.categories.ItemResistance;
import com.endlessxaura.lso_compatibilities.config.categories.NamedBiomeTemperature;
import com.endlessxaura.lso_compatibilities.config.categories.NamedGlovedArmorSetResistance;
import com.endlessxaura.lso_compatibilities.config.categories.NamedItemResistance;

/*
    Provides compatibility between LSO and Deep Aether
*/
public class DeepAetherConfig {
    public boolean enabled = true;
    public NamedBiomeTemperature cloudBiome = new NamedBiomeTemperature("cloud", .5f, false);
    public NamedBiomeTemperature goldenHeightsBiome = new NamedBiomeTemperature("golden_heights", .95f, false);
    public NamedBiomeTemperature goldenGroveBiome = new NamedBiomeTemperature("golden_grove", .95f, false);
    public NamedGlovedArmorSetResistance skyjadeArmorResistances = new NamedGlovedArmorSetResistance(
        "skyjade",
        new ItemResistance(0.5f, 0f),
        new ItemResistance(1f, 0f),
        new ItemResistance(1f, 0f),
        new ItemResistance(0.5f, 0f),
        new ItemResistance(0.25f, 0f)
    );
    public NamedGlovedArmorSetResistance stratusArmorResistances = new NamedGlovedArmorSetResistance(
        "stratus",
        new ItemResistance(1f, 0.5f),
        new ItemResistance(2f, 1f),
        new ItemResistance(2f, 1f),
        new ItemResistance(1f, 0.5f),
        new ItemResistance(0.5f, 0.25f)
    );
    public NamedGlovedArmorSetResistance stormforgedArmorResistances = new NamedGlovedArmorSetResistance(
        "stormforged",
        new ItemResistance(0.5f, 0.5f),
        new ItemResistance(1.5f, 1.5f),
        new ItemResistance(1f, 1f),
        new ItemResistance(0.5f, 0.5f),
        new ItemResistance(0.25f, 0.25f)
    );
    public NamedItemResistance sunCoreTemp = new NamedItemResistance("sun_core", 0, 2f);
    public NamedItemResistance afterburnerTemp = new NamedItemResistance("afterburner", 0, 2f);
    public NamedItemResistance cloudCapeResistance = new NamedItemResistance("cloud_cape", 0.5f, 0.5f);
}
