package com.endlessxaura.lso_compatibilities.config;

import com.endlessxaura.lso_compatibilities.config.categories.GlovedArmorSetResistance;
import com.endlessxaura.lso_compatibilities.config.categories.ItemResistance;
import com.endlessxaura.lso_compatibilities.config.categories.NamedBiomeTemperature;
import com.endlessxaura.lso_compatibilities.config.categories.NamedItemResistance;
import com.endlessxaura.lso_compatibilities.config.categories.NamedItemThirst;

/*
    Provides compatibility between LSO and Deep Aether
*/
public class DeepAetherConfig {
    public boolean enabled = true;
    public NamedBiomeTemperature cloudBiome = new NamedBiomeTemperature("cloud", -1f);
    public NamedBiomeTemperature aerlanvenderFieldsBiome = new NamedBiomeTemperature("aerlavender_fields", 1f);
    public NamedBiomeTemperature aerglowForestBiome = new NamedBiomeTemperature("aerglow_forest", 0f);
    public NamedBiomeTemperature blueAerglowForestBiome = new NamedBiomeTemperature("blue_aerglow_forest", 0f);
    public NamedBiomeTemperature mysticAerglowForestBiome = new NamedBiomeTemperature("mystic_aerglow_forest", 0f);
    public NamedBiomeTemperature goldenHeightsBiome = new NamedBiomeTemperature("golden_heights", 1f);
    public NamedBiomeTemperature goldenGroveBiome = new NamedBiomeTemperature("golden_grove", 1f);
    public NamedBiomeTemperature luminscentForestBiome = new NamedBiomeTemperature("luminescent_forest", 0f);
    public NamedBiomeTemperature yagwoodSwampBiome = new NamedBiomeTemperature("yagroot_swamp", -1f);
    public GlovedArmorSetResistance skyjadeArmorResistances = new GlovedArmorSetResistance(
        "skyjade",
        new ItemResistance(0.5f, 0f),
        new ItemResistance(1f, 0f),
        new ItemResistance(1f, 0f),
        new ItemResistance(0.5f, 0f),
        new ItemResistance(0.25f, 0f)
    );
    public GlovedArmorSetResistance stratusArmorResistances = new GlovedArmorSetResistance(
        "stratus",
        new ItemResistance(1f, 0.5f),
        new ItemResistance(2f, 1f),
        new ItemResistance(2f, 1f),
        new ItemResistance(1f, 0.5f),
        new ItemResistance(0.5f, 0.25f)
    );
    public GlovedArmorSetResistance stormforgedArmorResistances = new GlovedArmorSetResistance(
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
