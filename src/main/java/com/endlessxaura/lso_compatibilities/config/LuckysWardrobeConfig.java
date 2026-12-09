package com.endlessxaura.lso_compatibilities.config;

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
    public TaigaSetResistances taigaSetResistances = new TaigaSetResistances();
    public SnowySetResistances snowySetResistances = new SnowySetResistances();
    public SavannaSetResistances savannaSetResistances = new SavannaSetResistances();
    public SwampySetResistances swampySetResistances = new SwampySetResistances();
    public JungleSetResistances jungleSetResistances = new JungleSetResistances();
    public DesertSetResistances desertSetResistances = new DesertSetResistances();
    public EntertainersSetResistances entertainersSetResistances = new EntertainersSetResistances();

    public static class TaigaSetResistances implements INamedTemperatureCategory {
        public NamedItemResistance hood = new NamedItemResistance("taiga_hood", 1.5f, 0);
        public NamedItemResistance coat = new NamedItemResistance("taiga_coat", 3f, 0);
        public NamedItemResistance pants = new NamedItemResistance("taiga_pants", 2.5f, 0);
        public NamedItemResistance boots = new NamedItemResistance("taiga_boots", .5f, 0);

        public void apply(TemperatureDataProvider provider) {
            hood.apply(provider);
            coat.apply(provider);
            pants.apply(provider);
            boots.apply(provider);
        }
    }
    
    public static class SnowySetResistances implements INamedTemperatureCategory {
        public NamedItemResistance hat = new NamedItemResistance("snowy_hat", 1.5f, 0);
        public NamedItemResistance hood = new NamedItemResistance("snowy_hood", 1.5f, 0);
        public NamedItemResistance coat = new NamedItemResistance("snowy_coat", 3f, 0);
        public NamedItemResistance pants = new NamedItemResistance("snowy_pants", 2.5f, 0);
        public NamedItemResistance boots = new NamedItemResistance("snowy_boots", .5f, 0);

        public void apply(TemperatureDataProvider provider) {
            hat.apply(provider);
            hood.apply(provider);
            coat.apply(provider);
            pants.apply(provider);
            boots.apply(provider);
        }
    }
    
    public static class SavannaSetResistances implements INamedTemperatureCategory {
        public NamedItemResistance crown = new NamedItemResistance("savanna_floral_crown", 0f, 1.5f);
        public NamedItemResistance robe = new NamedItemResistance("savanna_robe", 0f, 3f);
        public NamedItemResistance pants = new NamedItemResistance("savanna_pants", 0f, 2.5f);
        public NamedItemResistance sandals = new NamedItemResistance("savanna_sandals", 0f, .5f);

        public void apply(TemperatureDataProvider provider) {
            crown.apply(provider);
            robe.apply(provider);
            pants.apply(provider);
            sandals.apply(provider);
        }
    }
    
    public static class SwampySetResistances implements INamedTemperatureCategory {
        public NamedItemResistance hat = new NamedItemResistance("swampy_hat", 0f, 1.5f);
        public NamedItemResistance robe = new NamedItemResistance("swampy_robe", 0f, 3f);
        public NamedItemResistance pants = new NamedItemResistance("swampy_pants", 0f, 2.5f);
        public NamedItemResistance shoes = new NamedItemResistance("swampy_shoes", 0f, .5f);

        public void apply(TemperatureDataProvider provider) {
            hat.apply(provider);
            robe.apply(provider);
            pants.apply(provider);
            shoes.apply(provider);
        }
    }
    
    public static class JungleSetResistances implements INamedTemperatureCategory {
        public NamedItemResistance robe = new NamedItemResistance("jungle_robe", 0f, 3f);
        public NamedItemResistance pants = new NamedItemResistance("jungle_pants", 0f, 2.5f);
        public NamedItemResistance sandals = new NamedItemResistance("jungle_sandals", 0f, .5f);

        public void apply(TemperatureDataProvider provider) {
            robe.apply(provider);
            pants.apply(provider);
            sandals.apply(provider);
        }
    }
    
    public static class DesertSetResistances implements INamedTemperatureCategory {
        public NamedItemResistance hat = new NamedItemResistance("desert_hat", 0f, 1.5f);
        public NamedItemResistance robe = new NamedItemResistance("desert_robe", 0f, 3f);
        public NamedItemResistance pants = new NamedItemResistance("desert_pants", 0f, 2.5f);
        public NamedItemResistance sandals = new NamedItemResistance("desert_sandals", 0f, .5f);

        public void apply(TemperatureDataProvider provider) {
            hat.apply(provider);
            robe.apply(provider);
            pants.apply(provider);
            sandals.apply(provider);
        }
    }
    
    public static class EntertainersSetResistances implements INamedTemperatureCategory {
        public NamedItemResistance hat = new NamedItemResistance("entertainers_hat", .5f, .5f);
        public NamedItemResistance shirt = new NamedItemResistance("entertainers_shirt", 1f, 1f);
        public NamedItemResistance pants = new NamedItemResistance("entertainers_pants", 1f, 1f);
        public NamedItemResistance shoes = new NamedItemResistance("entertainers_shoes", .5f, .5f);

        public void apply(TemperatureDataProvider provider) {
            hat.apply(provider);
            shirt.apply(provider);
            pants.apply(provider);
            shoes.apply(provider);
        }
    }
}
