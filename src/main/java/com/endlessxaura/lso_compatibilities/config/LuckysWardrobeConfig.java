package com.endlessxaura.lso_compatibilities.config;

import com.endlessxaura.lso_compatibilities.config.categories.NamedArmorSetResistance;
import com.endlessxaura.lso_compatibilities.config.categories.NamedItemResistance;
import com.endlessxaura.lso_compatibilities.config.utils.INamedTemperatureCategory;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

/*
    Provides compatibility between LSO and Lucky's Wardrobe
*/
public class LuckysWardrobeConfig {
    public NamedItemResistance hatResistance = new NamedItemResistance("hat", .5f, .5f);
    public NamedItemResistance topHatResistance = new NamedItemResistance("top_hat", .5f, .5f);
    public NamedItemResistance explorerHatResistance = new NamedItemResistance("explorers_hat", .5f, .5f);
    public NamedItemResistance farmersHatResistance = new NamedItemResistance("farmer_hat", 0f, 1f);
    public NamedItemResistance blacksmithsMaskResistance = new NamedItemResistance("blacksmith_mask", 0f, 1f);
    public NamedItemResistance chefHatResistance = new NamedItemResistance("chef_hat", 0f, .5f);
    public NamedItemResistance witchHatResistance = new NamedItemResistance("witch_hat", .5f, .5f);
    public NamedItemResistance foxHatResistance = new NamedItemResistance("fox_hat", 1.5f, 0f);
    public NamedItemResistance snowFoxHatResistance = new NamedItemResistance("snow_fox_hat", 1.5f, 0f);
    public NamedItemResistance wolfHatResistance = new NamedItemResistance("wolf_hat", 1.5f, 0f);
    public NamedItemResistance pandaHatResistance = new NamedItemResistance("panda_hat", 1.5f, 0f);
    public NamedItemResistance beeHatResistance = new NamedItemResistance("bee_hat", 0.5f, 0.5f);
    public NamedItemResistance scarfResistance = new NamedItemResistance("scarf", .5f, 0f);
    public NamedItemResistance leatherApronResistance = new NamedItemResistance("leather_apron", 0f, 0f);
    public NamedItemResistance hardenedLeatherApronResistance = new NamedItemResistance("hardened_leather_apron", 0f, 0f);
    public NamedItemResistance butchersApronResistance = new NamedItemResistance("butchers_apron", 0f, 0f);
    public NamedItemResistance clericsApronResistance = new NamedItemResistance("clerics_apron", 0f, 0f);
    public NamedItemResistance fishingApronResistance = new NamedItemResistance("fishing_apron", 0f, 0f);
    public NamedItemResistance chitonResistance = new NamedItemResistance("chiton", 0f, 0f);
    public NamedItemResistance masonsApronResistance = new NamedItemResistance("masons_apron", 0f, 0f);
    public NamedItemResistance woolVestResistance = new NamedItemResistance("wool_vest", .5f, 0f);
    public NamedArmorSetResistance taigaSetResistances = new NamedArmorSetResistance("taiga")
        .withPiece("hood", 1.5f, 0)
        .withPiece("coat", 3f, 0)
        .withPiece("pants", 2.5f, 0)
        .withPiece("boots", .5f, 0);
    public NamedArmorSetResistance snowySetResistances = new NamedArmorSetResistance("snowy")
        .withPiece("hat", 1.5f, 0)
        .withPiece("hood", 1.5f, 0)
        .withPiece("coat", 3f, 0)
        .withPiece("pants", 2.5f, 0)
        .withPiece("boots", .5f, 0);
    public NamedArmorSetResistance savannaSetResistances = new NamedArmorSetResistance("savanna")
        .withPiece("floral_crown", 0f, 1.5f)
        .withPiece("robe", 0f, 3f)
        .withPiece("pants", 0f, 2.5f)
        .withPiece("sandals", 0f, .5f);
    public NamedArmorSetResistance swampySetResistances = new NamedArmorSetResistance("swampy")
        .withPiece("hat", 0, 1.5f)
        .withPiece("robe", 0, 3f)
        .withPiece("pants", 0, 2.5f)
        .withPiece("shoes", 0, .5f);
    public NamedArmorSetResistance jungleSetResistances = new NamedArmorSetResistance("jungle")
        .withPiece("robe", 0, 3f)
        .withPiece("pants", 0, 2.5f)
        .withPiece("sandals", 0, .5f);
    public NamedArmorSetResistance desertSetResistances = new NamedArmorSetResistance("desert")
        .withPiece("hat", 0, 1.5f)
        .withPiece("robe", 0, 3f)
        .withPiece("pants", 0, 2.5f)
        .withPiece("sandals", 0, .5f);
    public NamedArmorSetResistance entertainersSetResistances = new NamedArmorSetResistance("entertainers")
        .withPiece("hat", .5f, .5f)
        .withPiece("shirt", 1f, 1f)
        .withPiece("pants", 1f, 1f)
        .withPiece("shoes", .5f, .5f);
}
