package com.endlessxaura.lso_compatibilities.config;

import com.endlessxaura.lso_compatibilities.config.categories.ArmorSetResistance;
import com.endlessxaura.lso_compatibilities.config.categories.ItemResistance;

/*
    Provides compatibility between LSO and Lucky's Armory
*/
public class LuckysArmoryConfig {
    public ArmorSetResistance heavyIronArmorResistances = new ArmorSetResistance(
        "heavy_iron", 
        new ItemResistance(0, 0.75f),
        new ItemResistance(0, 1.25f),
        new ItemResistance(0, 1.25f),
        new ItemResistance(0, 0.75f)
    );
    public ArmorSetResistance heavyGoldenArmorResistances = new ArmorSetResistance(
        "heavy_golden", 
        new ItemResistance(0.75f, 0),
        new ItemResistance(1.25f, 0),
        new ItemResistance(1.25f, 0),
        new ItemResistance(0.75f, 0)
    );
    public ArmorSetResistance heavyDiamondArmorResistances = new ArmorSetResistance(
        "heavy_diamond", 
        new ItemResistance(0, 0.75f),
        new ItemResistance(0, 1.75f),
        new ItemResistance(0, 1.25f),
        new ItemResistance(0, 1.25f)
    );
    public ArmorSetResistance heavyNetheriteArmorResistances = new ArmorSetResistance(
        "heavy_netherite", 
        new ItemResistance(1.25f, 0f),
        new ItemResistance(2.25f, 0f),
        new ItemResistance(1.75f, 0f),
        new ItemResistance(1.75f, 0f)
    );
    public ArmorSetResistance lightIronArmorResistances = new ArmorSetResistance(
        "light_iron", 
        new ItemResistance(0, 0.25f),
        new ItemResistance(0, .75f),
        new ItemResistance(0, .75f),
        new ItemResistance(0, .25f)
    );
    public ArmorSetResistance lightGoldenArmorResistances = new ArmorSetResistance(
        "light_golden", 
        new ItemResistance(0.25f, 0),
        new ItemResistance(.75f, 0),
        new ItemResistance(.75f, 0),
        new ItemResistance(0.25f, 0)
    );
    public ArmorSetResistance lightDiamondArmorResistances = new ArmorSetResistance(
        "light_diamond", 
        new ItemResistance(0, 0.25f),
        new ItemResistance(0, 1.25f),
        new ItemResistance(0, .75f),
        new ItemResistance(0, .75f)
    );
    public ArmorSetResistance lightNetheriteArmorResistances = new ArmorSetResistance(
        "light_netherite", 
        new ItemResistance(.75f, 0f),
        new ItemResistance(1.75f, 0f),
        new ItemResistance(1.25f, 0f),
        new ItemResistance(1.25f, 0f)
    );
}
