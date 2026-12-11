package com.endlessxaura.lso_compatibilities.config;

import com.endlessxaura.lso_compatibilities.config.categories.NamedArmorSetResistance;
import com.endlessxaura.lso_compatibilities.config.categories.ItemResistance;
import com.endlessxaura.lso_compatibilities.config.categories.NamedBlockTemperature;
import com.endlessxaura.lso_compatibilities.config.categories.NamedItemResistance;
import com.endlessxaura.lso_compatibilities.config.utils.INamedTemperatureCategory;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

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
    public NamedArmorSetResistance ironwoodSet = new NamedArmorSetResistance(
        "ironwood", 
        new ItemResistance(.5f, .5f), 
        new ItemResistance(1, 1),
        new ItemResistance(1, 1),
        new ItemResistance(.5f, .5f)
    );

    public NamedArmorSetResistance steeleafSet = new NamedArmorSetResistance(
        "steeleaf", 
        new ItemResistance(0, 1f), 
        new ItemResistance(0, 1.5f), 
        new ItemResistance(0, 1f), 
        new ItemResistance(0, .5f)
    );

    public NamedArmorSetResistance knightmetalSet = new NamedArmorSetResistance(
        "knightmetal", 
        new ItemResistance(0, .5f), 
        new ItemResistance(0, 1.5f),
        new ItemResistance(0, 1.5f),
        new ItemResistance(0, .5f)
    );

    public NamedArmorSetResistance fierySet = new NamedArmorSetResistance(
        "fiery",
        new ItemResistance( 1f, 0.5f),
        new ItemResistance(2f, 1f),
        new ItemResistance(2f, 1f),
        new ItemResistance(1f, .5f)
    );

    public NamedArmorSetResistance arcticSet = new NamedArmorSetResistance(
        "arctic", 
        new ItemResistance(1.5f, 0),
        new ItemResistance(3f, 0),
        new ItemResistance(2.5f, 0),
        new ItemResistance(.5f, 0)
    );

    public NamedArmorSetResistance yetiSet = new NamedArmorSetResistance(
        "yeti", 
        new ItemResistance(1.5f, 0),
        new ItemResistance(3f, 0),
        new ItemResistance(2.5f, 0),
        new ItemResistance(.5f, 0)
    );

    public NamedArmorSetResistance phantomSet = new NamedArmorSetResistance(
        "phantom", 
        new ItemResistance(0, .5f), 
        new ItemResistance(0, 1.5f),
        new ItemResistance(0, 1.5f),
        new ItemResistance(0, .5f)
    );

    public NamedArmorSetResistance nagaSet = new NamedArmorSetResistance(
        "naga", 
        new ItemResistance(0, 1f),
        new ItemResistance(0, 2f),
        new ItemResistance(0, 2f),
        new ItemResistance(0, 1f)
    );

    public NamedItemResistance mysticCrown = new NamedItemResistance("mystic_crown", 0.5f, 0.5f);

    public TravellerSetResistances travellersSet = new TravellerSetResistances();

    public static class TravellerSetResistances implements INamedTemperatureCategory {
        private final String material = "travellers";

        public NamedItemResistance goggles = new NamedItemResistance(material + "_goggles", 0f, 0f);
        public NamedItemResistance vest = new NamedItemResistance(material + "_vest", 1.5f, 1.5f);
        public NamedItemResistance wings = new NamedItemResistance(material + "_wings", 0.5f, 0.5f);
        public NamedItemResistance belt = new NamedItemResistance(material + "_belt", 0.5f, 0.5f);
        public NamedItemResistance boots = new NamedItemResistance(material + "_boots", 0.5f, 0.5f);
        public NamedItemResistance gloves = new NamedItemResistance(material + "_gloves", 0.25f, 0.25f);

        @Override
        public void apply(TemperatureDataProvider provider) {
            goggles.apply(provider);
            vest.apply(provider);
            wings.apply(provider);
            belt.apply(provider);
            boots.apply(provider);
            gloves.apply(provider);
        }
    }
}
