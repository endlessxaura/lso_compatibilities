package com.endlessxaura.lso_compatibilities.config;

import com.endlessxaura.lso_compatibilities.config.categories.NamedArmorSetResistance;
import com.endlessxaura.lso_compatibilities.StandardNames;
import com.endlessxaura.lso_compatibilities.config.categories.NamedBlockTemperature;
import com.endlessxaura.lso_compatibilities.config.categories.NamedItemResistance;

/*
    Provides compatibility between LSO and The Twilight Forest.
*/
public class TwilightForestConfig {

    // Blocks
    // Make Aurora blocks cold?
    public NamedBlockTemperature smoker = new NamedBlockTemperature("smoker", 1f);
    public NamedBlockTemperature encasedSmoker = new NamedBlockTemperature("smoker", 0f, new String[] { "active,true,1" });
    public NamedBlockTemperature firejet = new NamedBlockTemperature("fire_jet", 0f, new String[] {"state,popping,1", "state,flame,2"});
    public NamedBlockTemperature encasedFirejet = new NamedBlockTemperature("encased_fire_jet", 0f, new String[] {"state,popping,1", "state,flame,2"});
    public NamedBlockTemperature fieryBlock = new NamedBlockTemperature("fiery_block", 2f);
    
    // Armor    
    public NamedArmorSetResistance ironwoodSet = new NamedArmorSetResistance("ironwood")
        .withPiece(StandardNames.Helmet, .5f, .5f)
        .withPiece(StandardNames.Chestplate, 1, 1)
        .withPiece(StandardNames.Leggings, 1, 1)
        .withPiece(StandardNames.Boots, .5f, .5f);

    public NamedArmorSetResistance steeleafSet = new NamedArmorSetResistance("steeleaf")
        .withPiece(StandardNames.Helmet, 0, 1f)
        .withPiece(StandardNames.Chestplate, 0, 1.5f)
        .withPiece(StandardNames.Leggings, 0, 1f)
        .withPiece(StandardNames.Boots, 0, .5f);

    public NamedArmorSetResistance knightmetalSet = new NamedArmorSetResistance("knightmetal")
        .withPiece(StandardNames.Helmet, 0, .5f)
        .withPiece(StandardNames.Chestplate, 0, 1.5f)
        .withPiece(StandardNames.Leggings, 0, 1.5f)
        .withPiece(StandardNames.Boots, 0, .5f);

    public NamedArmorSetResistance fierySet = new NamedArmorSetResistance("fiery")
        .withPiece(StandardNames.Helmet, 1f, .5f)
        .withPiece(StandardNames.Chestplate, 2f, 1f)
        .withPiece(StandardNames.Leggings, 2f, 1f)
        .withPiece(StandardNames.Boots, 1f, .5f);

    public NamedArmorSetResistance arcticSet = new NamedArmorSetResistance("arctic")
        .withPiece(StandardNames.Helmet, 1.5f, 0f)
        .withPiece(StandardNames.Chestplate, 3f, 0f)
        .withPiece(StandardNames.Leggings, 2.5f, 0f)
        .withPiece(StandardNames.Boots, .5f, 0f);

    public NamedArmorSetResistance yetiSet = new NamedArmorSetResistance("yeti")
        .withPiece(StandardNames.Helmet, 1.5f, 0f)
        .withPiece(StandardNames.Chestplate, 3f, 0f)
        .withPiece(StandardNames.Leggings, 2.5f, 0f)
        .withPiece(StandardNames.Boots, .5f, 0f);

    public NamedArmorSetResistance phantomSet = new NamedArmorSetResistance("phantom")
        .withPiece(StandardNames.Helmet, 0f, 0.5f)
        .withPiece(StandardNames.Chestplate, 0f, 1.5f);

    public NamedArmorSetResistance nagaSet = new NamedArmorSetResistance("naga")
        .withPiece(StandardNames.Chestplate, 0f, 2f)
        .withPiece(StandardNames.Leggings, 0f, 2f);

    public NamedItemResistance mysticCrown = new NamedItemResistance("mystic_crown", 0.5f, 0.5f);

    public NamedArmorSetResistance travellersSet = new NamedArmorSetResistance("travellers")
        .withPiece("goggles", 0, 0)
        .withPiece("vest", 1.5f, 1.5f)
        .withPiece("wings", .5f, .5f)
        .withPiece("belt", .5f, .5f)
        .withPiece("boots", .5f, .5f)
        .withPiece("gloves", .25f, .25f);
}
