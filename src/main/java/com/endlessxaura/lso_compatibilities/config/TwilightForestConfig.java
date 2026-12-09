package com.endlessxaura.lso_compatibilities.config;

import com.endlessxaura.lso_compatibilities.config.categories.ArmorSetResistance;
import com.endlessxaura.lso_compatibilities.config.categories.ItemResistance;
import com.endlessxaura.lso_compatibilities.config.categories.NamedBiomeTemperature;
import com.endlessxaura.lso_compatibilities.config.categories.NamedBlockTemperature;
import com.endlessxaura.lso_compatibilities.config.categories.NamedDimensionTemperature;
import com.endlessxaura.lso_compatibilities.config.categories.NamedItemResistance;
import com.endlessxaura.lso_compatibilities.config.utils.INamedTemperatureCategory;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

/*
    Provides compatibility between LSO and The Twilight Forest.
*/
public class TwilightForestConfig {
    // World (biome temps apply at like 20x)
    public NamedDimensionTemperature twilightForest = new NamedDimensionTemperature("twilight_forest", 20f);
    public NamedBiomeTemperature swamp = new NamedBiomeTemperature("swamp", .5f);
    public NamedBiomeTemperature fireSwamp = new NamedBiomeTemperature("fire_swamp", 1f);
    public NamedBiomeTemperature darkForest = new NamedBiomeTemperature("dark_forest", 0f);
    public NamedBiomeTemperature darkForestCenter = new NamedBiomeTemperature("dark_forest_center", 0f);
    public NamedBiomeTemperature snowyForest = new NamedBiomeTemperature("snowy_forest", -.1f);
    public NamedBiomeTemperature glacier = new NamedBiomeTemperature("glacier", -.25f);
    public NamedBiomeTemperature thornlands = new NamedBiomeTemperature("thornlands", .5f);  // The thornlands should be a comfortable temperature

    // Blocks
    // Make Aurora blocks cold?
    public NamedBlockTemperature smoker = new NamedBlockTemperature("smoker", 1f);
    public NamedBlockTemperature encasedSmoker = new NamedBlockTemperature("smoker", 0f, new String[] { "active,true,1" });
    public NamedBlockTemperature firejet = new NamedBlockTemperature("fire_jet", 0f, new String[] {"state,popping,1", "state,flame,2"});
    public NamedBlockTemperature encasedFirejet = new NamedBlockTemperature("encased_fire_jet", 0f, new String[] {"state,popping,1", "state,flame,2"});
    public NamedBlockTemperature fieryBlock = new NamedBlockTemperature("fiery_block", 2f);
    
    // Armor    
    public ArmorSetResistance ironwoodSet = new ArmorSetResistance(
        "ironwood", 
        new ItemResistance(.5f, .5f), 
        new ItemResistance(1, 1),
        new ItemResistance(1, 1),
        new ItemResistance(.5f, .5f)
    );

    public ArmorSetResistance steeleafSet = new ArmorSetResistance(
        "steeleaf", 
        new ItemResistance(0, 1f), 
        new ItemResistance(0, 1.5f), 
        new ItemResistance(0, 1f), 
        new ItemResistance(0, .5f)
    );

    public ArmorSetResistance knightmetalSet = new ArmorSetResistance(
        "knightmetal", 
        new ItemResistance(0, .5f), 
        new ItemResistance(0, 1.5f),
        new ItemResistance(0, 1.5f),
        new ItemResistance(0, .5f)
    );

    public ArmorSetResistance fierySet = new ArmorSetResistance(
        "fiery",
        new ItemResistance( 1f, 0.5f),
        new ItemResistance(2f, 1f),
        new ItemResistance(2f, 1f),
        new ItemResistance(1f, .5f)
    );

    public ArmorSetResistance arcticSet = new ArmorSetResistance(
        "arctic", 
        new ItemResistance(1.5f, 0),
        new ItemResistance(3f, 0),
        new ItemResistance(2.5f, 0),
        new ItemResistance(.5f, 0)
    );

    public ArmorSetResistance yetiSet = new ArmorSetResistance(
        "yeti", 
        new ItemResistance(1.5f, 0),
        new ItemResistance(3f, 0),
        new ItemResistance(2.5f, 0),
        new ItemResistance(.5f, 0)
    );

    public ArmorSetResistance phantomSet = new ArmorSetResistance(
        "phantom", 
        new ItemResistance(0, .5f), 
        new ItemResistance(0, 1.5f),
        new ItemResistance(0, 1.5f),
        new ItemResistance(0, .5f)
    );

    public ArmorSetResistance nagaSet = new ArmorSetResistance(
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
