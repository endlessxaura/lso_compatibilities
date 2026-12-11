package com.endlessxaura.lso_compatibilities.config;

import com.endlessxaura.lso_compatibilities.config.categories.NamedArmorSetResistance;
import com.endlessxaura.lso_compatibilities.StandardNames;

/*
    Provides compatibility between LSO and Lucky's Armory
*/
public class LuckysArmoryConfig {
    public NamedArmorSetResistance heavyIronArmorResistances = new NamedArmorSetResistance("heavy_iron")
        .withPiece(StandardNames.Helmet, 0, 0.75f)
        .withPiece(StandardNames.Chestplate, 0, 1.25f)
        .withPiece(StandardNames.Leggings, 0, 1.25f)
        .withPiece(StandardNames.Boots, 0, .75f);
    public NamedArmorSetResistance heavyGoldenArmorResistances = new NamedArmorSetResistance("heavy_golden")
        .withPiece(StandardNames.Helmet, 0.75f, 0)
        .withPiece(StandardNames.Chestplate, 1.25f, 0)
        .withPiece(StandardNames.Leggings, 1.25f, 0)
        .withPiece(StandardNames.Boots, .75f, 0);
    public NamedArmorSetResistance heavyDiamondArmorResistances = new NamedArmorSetResistance("heavy_diamond")
        .withPiece(StandardNames.Helmet, 0, 0.75f)
        .withPiece(StandardNames.Chestplate, 0, 1.75f)
        .withPiece(StandardNames.Leggings, 0, 1.25f)
        .withPiece(StandardNames.Boots, 0, 1.25f);
    public NamedArmorSetResistance heavyNetheriteArmorResistances = new NamedArmorSetResistance("heavy_netherite")
        .withPiece(StandardNames.Helmet, 1.25f, 0f)
        .withPiece(StandardNames.Chestplate, 2.25f, 0f)
        .withPiece(StandardNames.Leggings, 1.75f, 0f)
        .withPiece(StandardNames.Boots, 1.75f, 0f);
    public NamedArmorSetResistance lightIronArmorResistances = new NamedArmorSetResistance("light_iron")
        .withPiece(StandardNames.Chestplate, 0, .75f)
        .withPiece(StandardNames.Leggings, 0, .75f);
    public NamedArmorSetResistance lightGoldenArmorResistances = new NamedArmorSetResistance("light_golden")
        .withPiece(StandardNames.Chestplate, .75f, 0f)
        .withPiece(StandardNames.Leggings, .75f, 0f);
    public NamedArmorSetResistance lightDiamondArmorResistances = new NamedArmorSetResistance("light_diamond")
        .withPiece(StandardNames.Chestplate, 0f, 1.25f)
        .withPiece(StandardNames.Leggings, 0f, .75f);
    public NamedArmorSetResistance lightNetheriteArmorResistances = new NamedArmorSetResistance("light_netherite")
        .withPiece(StandardNames.Chestplate, 1.75f, 0f)
        .withPiece(StandardNames.Leggings, 1.25f, 0f);
}
