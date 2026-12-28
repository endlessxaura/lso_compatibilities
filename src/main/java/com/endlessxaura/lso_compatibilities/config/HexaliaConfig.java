package com.endlessxaura.lso_compatibilities.config;

import com.endlessxaura.lso_compatibilities.config.categories.NamedArmorSetResistance;
import com.endlessxaura.lso_compatibilities.config.categories.NamedBlockTemperature;
import com.endlessxaura.lso_compatibilities.config.categories.NamedConsumableTemperature;
import com.endlessxaura.lso_compatibilities.config.categories.NamedItemResistance;

import sfiomn.legendarysurvivaloverhaul.api.temperature.TemporaryModifierGroupEnum;

public class HexaliaConfig {
    public static NamedConsumableTemperature chillberryTemp = new NamedConsumableTemperature("chillberries", TemporaryModifierGroupEnum.FOOD, -1);
    public static NamedConsumableTemperature chillberryPieTemp = new NamedConsumableTemperature("chillberry_pie", TemporaryModifierGroupEnum.FOOD, -2);
    public static NamedItemResistance ghostveil = new NamedItemResistance("ghostveil", 0.5f, 0.5f);
    public static NamedItemResistance bogshadeBoots = new NamedItemResistance("bogshade_boots", 1f, 0f);
    public static NamedArmorSetResistance silkweaveArmor = new NamedArmorSetResistance("silkweave")
        .withPiece("hood", 1.25f, 0f)
        .withPiece("mantle", 1.75f, 0f)
        .withPiece("bindings", 1.25f, 0f)
        .withPiece("footwraps", .75f, 0f);
    public static NamedArmorSetResistance bloomwrapArmor = new NamedArmorSetResistance("bloomwrap")
        .withPiece("hat", 1, 1f)
        .withPiece("robes", 1.5f, 1.5f)
        .withPiece("leggings", 1, 1f)
        .withPiece("boots", .5f, .5f);
    public static NamedArmorSetResistance moonweaveArmor = new NamedArmorSetResistance("moonweave")
        .withPiece("hood", 1.5f, 0f)
        .withPiece("mantle", 2f, 0f)
        .withPiece("bindings", 1.5f, 0f)
        .withPiece("footwraps", 1f, 0f);
    public static NamedBlockTemperature censer = new NamedBlockTemperature("censer", 0)
        .withState("lit", "true", 3f);
    public static NamedBlockTemperature smallCauldron = new NamedBlockTemperature("small_cauldron", 0)
        .withState("lit", "true", 4f);
    public static NamedBlockTemperature candleSkull = new NamedBlockTemperature("candle_skull", 0f)
        .withState("lit", "true", 1f);
    public static NamedBlockTemperature witherCandleSkull = new NamedBlockTemperature("wither_candle_skull", 0f)
        .withState("lit", "true", -1f);
}
