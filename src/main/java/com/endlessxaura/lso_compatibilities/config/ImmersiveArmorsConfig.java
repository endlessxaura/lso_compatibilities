package com.endlessxaura.lso_compatibilities.config;

import com.endlessxaura.lso_compatibilities.StandardNames;
import com.endlessxaura.lso_compatibilities.config.categories.NamedArmorSetResistance;

/*
    Provides custom temperature and thirst values for Immersive Armors
*/
public class ImmersiveArmorsConfig {
    public static NamedArmorSetResistance witherSet = new NamedArmorSetResistance("wither")
        .withPiece(StandardNames.Helmet, 1f, 1f)
        .withPiece(StandardNames.Chestplate, 1.5f, 1.5f)
        .withPiece(StandardNames.Leggings, 1f, 1f)
        .withPiece(StandardNames.Boots, .5f, .5f);
    public static NamedArmorSetResistance warriorSet = new NamedArmorSetResistance("warrior")
        .withPiece(StandardNames.Helmet, 1.25f, 0)
        .withPiece(StandardNames.Chestplate, 1.75f, 0)
        .withPiece(StandardNames.Leggings, 1.25f, 0)
        .withPiece(StandardNames.Boots, .75f, 0);
    public static NamedArmorSetResistance heavySet = new NamedArmorSetResistance("heavy")
        .withPiece(StandardNames.Helmet, 0, 0.75f)
        .withPiece(StandardNames.Chestplate, 0, 1.25f)
        .withPiece(StandardNames.Leggings, 0, 1.25f)
        .withPiece(StandardNames.Boots, 0, .75f);
    public static NamedArmorSetResistance robeSet = new NamedArmorSetResistance("robe")
        .withPiece(StandardNames.Helmet, 0, 1f)
        .withPiece(StandardNames.Chestplate, 0, 2f)
        .withPiece(StandardNames.Leggings, 0, 1.5f)
        .withPiece(StandardNames.Boots, 0, 1.5f);
    public static NamedArmorSetResistance slimeSet = new NamedArmorSetResistance("slime")
        .withPiece(StandardNames.Helmet, .5f, .5f)
        .withPiece(StandardNames.Chestplate, 1f, 1f)
        .withPiece(StandardNames.Leggings, 1f, 1f)
        .withPiece(StandardNames.Boots, .5f, .5f);
    public static NamedArmorSetResistance divineSet = new NamedArmorSetResistance("divine")
        .withPiece(StandardNames.Helmet, .5f, 1f)
        .withPiece(StandardNames.Chestplate, 1f, 2f)
        .withPiece(StandardNames.Leggings, 1f, 1.5f)
        .withPiece(StandardNames.Boots, .5f, 1.5f);
    public static NamedArmorSetResistance woodenSet = new NamedArmorSetResistance("wooden")
        .withPiece(StandardNames.Helmet, .25f, .25f)
        .withPiece(StandardNames.Chestplate, .5f, .5f)
        .withPiece(StandardNames.Leggings, .5f, .5f)
        .withPiece(StandardNames.Boots, .25f, .25f);
    public static NamedArmorSetResistance steampunk = new NamedArmorSetResistance("steampunk")
        .withPiece(StandardNames.Helmet, .5f, .5f)
        .withPiece(StandardNames.Chestplate, 1f, 1f)
        .withPiece(StandardNames.Leggings, 1f, 1f)
        .withPiece(StandardNames.Boots, .5f, .5f);
}
