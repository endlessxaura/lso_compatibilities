package com.endlessxaura.lso_compatibilities.config;

import com.endlessxaura.lso_compatibilities.config.categories.NamedArmorSetResistance;
import com.endlessxaura.lso_compatibilities.config.categories.ItemResistance;

/*
    Provides compatibility between LSO and Lucky's Armory
*/
public class LuckysArmoryConfig {
    public NamedArmorSetResistance heavyIronArmorResistances = new NamedArmorSetResistance(
        "heavy_iron", 
        new ItemResistance(0, 0.75f),
        new ItemResistance(0, 1.25f),
        new ItemResistance(0, 1.25f),
        new ItemResistance(0, 0.75f)
    );
    public NamedArmorSetResistance heavyGoldenArmorResistances = new NamedArmorSetResistance(
        "heavy_golden", 
        new ItemResistance(0.75f, 0),
        new ItemResistance(1.25f, 0),
        new ItemResistance(1.25f, 0),
        new ItemResistance(0.75f, 0)
    );
    public NamedArmorSetResistance heavyDiamondArmorResistances = new NamedArmorSetResistance(
        "heavy_diamond", 
        new ItemResistance(0, 0.75f),
        new ItemResistance(0, 1.75f),
        new ItemResistance(0, 1.25f),
        new ItemResistance(0, 1.25f)
    );
    public NamedArmorSetResistance heavyNetheriteArmorResistances = new NamedArmorSetResistance(
        "heavy_netherite", 
        new ItemResistance(1.25f, 0f),
        new ItemResistance(2.25f, 0f),
        new ItemResistance(1.75f, 0f),
        new ItemResistance(1.75f, 0f)
    );
    public NamedArmorSetResistance lightIronArmorResistances = new NamedArmorSetResistance(
        "light_iron", 
        new ItemResistance(0, 0.25f),
        new ItemResistance(0, .75f),
        new ItemResistance(0, .75f),
        new ItemResistance(0, .25f)
    );
    public NamedArmorSetResistance lightGoldenArmorResistances = new NamedArmorSetResistance(
        "light_golden", 
        new ItemResistance(0.25f, 0),
        new ItemResistance(.75f, 0),
        new ItemResistance(.75f, 0),
        new ItemResistance(0.25f, 0)
    );
    public NamedArmorSetResistance lightDiamondArmorResistances = new NamedArmorSetResistance(
        "light_diamond", 
        new ItemResistance(0, 0.25f),
        new ItemResistance(0, 1.25f),
        new ItemResistance(0, .75f),
        new ItemResistance(0, .75f)
    );
    public NamedArmorSetResistance lightNetheriteArmorResistances = new NamedArmorSetResistance(
        "light_netherite", 
        new ItemResistance(.75f, 0f),
        new ItemResistance(1.75f, 0f),
        new ItemResistance(1.25f, 0f),
        new ItemResistance(1.25f, 0f)
    );
}
