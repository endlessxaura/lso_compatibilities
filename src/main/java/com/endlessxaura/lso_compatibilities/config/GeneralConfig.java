package com.endlessxaura.lso_compatibilities.config;

import com.endlessxaura.lso_compatibilities.StandardNames;
import com.endlessxaura.lso_compatibilities.config.categories.ArmorSetResistance;
import com.endlessxaura.lso_compatibilities.config.categories.BiomeTemperature;
import com.endlessxaura.lso_compatibilities.config.categories.ConsumableTemperature;
import com.endlessxaura.lso_compatibilities.config.categories.ConsumableThirst;

import sfiomn.legendarysurvivaloverhaul.api.temperature.TemporaryModifierGroupEnum;
import sfiomn.legendarysurvivaloverhaul.registry.MobEffectRegistry;

public class GeneralConfig {

    // All raw fruit uses this, e.g. berries, apples, etc
    public static ConsumableThirst fruitThirst = new ConsumableThirst(2, .5f);

    // Use this for fruit medleys
    public static ConsumableThirst fruitMedleyThirst = new ConsumableThirst(6, 2);

    // Use this for all potions
    public static ConsumableThirst potionThirst = new ConsumableThirst(6, 1.5f);

    // Use this for all soups
    public static ConsumableThirst soupThirst = new ConsumableThirst(4, 2);
    public static ConsumableTemperature hotSoupTemperature = new ConsumableTemperature(TemporaryModifierGroupEnum.FOOD, 1, 1200);

    // Use this to emulate water
    public static ConsumableThirst water = new ConsumableThirst(3, 0);
    public static ConsumableThirst dirtyWater = new ConsumableThirst(3, 0)
        .withEffect(new ConsumableThirst.OnConsume(MobEffectRegistry.THIRST.get(), 300, .75f));
    public static ConsumableTemperature tea = new ConsumableTemperature(TemporaryModifierGroupEnum.DRINK, 1, 1200);

    // Use these to emulate minecraft biomes
    public static class Biome {
        public static BiomeTemperature ocean = new BiomeTemperature(.5f, false);
        public static BiomeTemperature frozenOcean = new BiomeTemperature(0f, false);
        public static BiomeTemperature grove = new BiomeTemperature(-.2f, false);
        public static BiomeTemperature snowySlopes = new BiomeTemperature(-.3f, false);
        public static BiomeTemperature jaggedPeaks = new BiomeTemperature(-.7f, false);
        public static BiomeTemperature stonyPeaks = new BiomeTemperature(1f, false);
        public static BiomeTemperature cherryGrove = new BiomeTemperature(.5f, false);
        public static BiomeTemperature meadow = new BiomeTemperature(.5f, false);
        public static BiomeTemperature windsweptHills = new BiomeTemperature(.2f, false);
        public static BiomeTemperature forest = new BiomeTemperature(.7f, false);
        public static BiomeTemperature taiga = new BiomeTemperature(.25f, false);
        public static BiomeTemperature snowyTaiga = new BiomeTemperature(-5f, false);
        public static BiomeTemperature birchForest = new BiomeTemperature(.6f, false);
        public static BiomeTemperature jungle = new BiomeTemperature(.95f, false);
        public static BiomeTemperature swamp = new BiomeTemperature(.8f, false);
        public static BiomeTemperature beach = new BiomeTemperature(.8f, false);
        public static BiomeTemperature snowyBeach = new BiomeTemperature(.05f, false);
        public static BiomeTemperature stonyShore = new BiomeTemperature(.2f, false);
        public static BiomeTemperature plains = new BiomeTemperature(.8f, false);
        public static BiomeTemperature snowyPlains = new BiomeTemperature(0f, false);
        public static BiomeTemperature tundra = new BiomeTemperature(0f, false);
        public static BiomeTemperature iceSpikes = new BiomeTemperature(0f, false);
        public static BiomeTemperature desert = new BiomeTemperature(2f, true);
        public static BiomeTemperature savannah = new BiomeTemperature(2f, true);
        public static BiomeTemperature badlands = new BiomeTemperature(2f, false);
    }

    // Use these to emulate LSO's base armor values
    public static class Armor {
        public static ArmorSetResistance leather = new ArmorSetResistance()
            .withPiece(StandardNames.Helmet, 1f, 0)
            .withPiece(StandardNames.Chestplate, 1.5f, 0)
            .withPiece(StandardNames.Leggings, 1f, 0)
            .withPiece(StandardNames.Boots, .5f, 0);
        public static ArmorSetResistance iron = new ArmorSetResistance()
            .withPiece(StandardNames.Helmet, 0, .5f)
            .withPiece(StandardNames.Chestplate, 0, 1f)
            .withPiece(StandardNames.Leggings, 0, 1f)
            .withPiece(StandardNames.Boots, 0, 0.5f);
        public static ArmorSetResistance snow =  new ArmorSetResistance()
            .withPiece(StandardNames.Helmet, 1.5f, 0f)
            .withPiece(StandardNames.Chestplate, 3f, 0f)
            .withPiece(StandardNames.Leggings, 2.5f, 0f)
            .withPiece(StandardNames.Boots, .5f, 0f);
    }
}
