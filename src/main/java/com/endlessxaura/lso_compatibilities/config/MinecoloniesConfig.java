package com.endlessxaura.lso_compatibilities.config;

import com.endlessxaura.lso_compatibilities.config.categories.ConsumableTemperature;
import com.endlessxaura.lso_compatibilities.config.categories.NamedArmorSetResistance;
import com.endlessxaura.lso_compatibilities.config.categories.NamedItemResistance;

import sfiomn.legendarysurvivaloverhaul.api.temperature.TemporaryModifierGroupEnum;

/*
    Provides custom compatibility values between LSO and Minecolonies.
*/
public class MinecoloniesConfig {
    public static NamedItemResistance santaHat = new NamedItemResistance("santa_hat", 1.5f, 0);
    public static NamedArmorSetResistance pirateSet = new NamedArmorSetResistance("pirate")
        .withPiece("hat", 0, 1f)
        .withPiece("cap", 0, 1f)
        .withPiece("top", 0, 1.5f)
        .withPiece("chest", 0, 1.5f)
        .withPiece("leggins", 0, 1f) // It's mispelled in the mod
        .withPiece("legs", 0, 1f)
        .withPiece("boots", 0, .5f)
        .withPiece("shoes", 0, .5f);
    public static ConsumableTemperature ravioli = new ConsumableTemperature(TemporaryModifierGroupEnum.FOOD, 1, 1200);
    public static ConsumableTemperature yogurt = new ConsumableTemperature(TemporaryModifierGroupEnum.FOOD, -1, 1200);
    public static NamedArmorSetResistance plateArmorSet = new NamedArmorSetResistance("plate_armor")
        .withPiece("helmet", 0, .5f)
        .withPiece("chest", 0, 1f)
        .withPiece("legs", 0, 1f)
        .withPiece("boots", 0, .5f);
}
