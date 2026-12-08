package com.endlessxaura.lso_compatibilities.config;

import com.endlessxaura.lso_compatibilities.LSOCompat;
import com.endlessxaura.lso_compatibilities.ModIds;
import com.endlessxaura.lso_compatibilities.config.categories.ItemResistance;
import com.endlessxaura.lso_compatibilities.config.categories.NamedItemResistance;
import com.endlessxaura.lso_compatibilities.config.utils.ConfigUtils;
import com.endlessxaura.lso_compatibilities.config.utils.NamedTemperatureCategory;

import dev.toma.configuration.config.Config;
import dev.toma.configuration.config.Configurable;
import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

/*
    Provides compatibility between LSO and Lucky's Wardrobe
*/
@Config(id = LSOCompat.MOD_ID + "." + ModIds.LuckysWardrobe)
public class LuckysWardrobeConfig {

    // Singleton pattern
    private static LuckysWardrobeConfig instance;
    
    /** 
     * Retrieves a singleton instance of the config, loading the configuration if needed
     */
    public static LuckysWardrobeConfig get() {
        if (instance == null) {
            instance = ConfigUtils.loadConfig(LuckysWardrobeConfig.class, ModIds.LuckysWardrobe);
        }
        return instance;
    }

    // Configuration
    @Configurable
    @Configurable.Comment("Whether this compatibility option is enabled. Set this to false if you have another compatibility mod you prefer.")
    public boolean enabled = true;

    @Configurable
    @Configurable.Comment("Temperature resistances for the basic hat")
    public NamedItemResistance hatResistance = new NamedItemResistance("hat", .5f, .5f);

    @Configurable
    @Configurable.Comment("Temperature resistances for the top hat")
    public NamedItemResistance topHatResistance = new NamedItemResistance("top_hat", .5f, .5f);

    @Configurable
    @Configurable.Comment("Temperature resistances for the explorer's hat")
    public NamedItemResistance explorerHatResistance = new NamedItemResistance("explorers_hat", .5f, .5f);

    @Configurable
    @Configurable.Comment("Temperature resistances for the farmer's hat")
    public NamedItemResistance farmersHatResistance = new NamedItemResistance("farmer_hat", 0f, 1f);

    @Configurable
    @Configurable.Comment("Temperature resistances for the blacksmith's mask")
    public NamedItemResistance blacksmithsMaskResistance = new NamedItemResistance("blacksmith_mask", 0f, 1f);

    @Configurable
    @Configurable.Comment("Temperature resistances for the chef hat")
    public NamedItemResistance chefHatResistance = new NamedItemResistance("chef_hat", 0f, .5f);

    @Configurable
    @Configurable.Comment("Temperature resistances for the witch hat")
    public NamedItemResistance witchHatResistance = new NamedItemResistance("witch_hat", .5f, .5f);

    @Configurable
    @Configurable.Comment("Temperature resistances for the fox hat")
    public NamedItemResistance foxHatResistance = new NamedItemResistance("fox_hat", 1.5f, 0f);

    @Configurable
    @Configurable.Comment("Temperature resistances for the snow fox hat")
    public NamedItemResistance snowFoxHatResistance = new NamedItemResistance("snow_fox_hat", 1.5f, 0f);

    @Configurable
    @Configurable.Comment("Temperature resistances for the wolf hat")
    public NamedItemResistance wolfHatResistance = new NamedItemResistance("wolf_hat", 1.5f, 0f);

    @Configurable
    @Configurable.Comment("Temperature resistances for the panda hat")
    public NamedItemResistance pandaHatResistance = new NamedItemResistance("panda_hat", 1.5f, 0f);

    @Configurable
    @Configurable.Comment("Temperature resistances for the bee hat")
    public NamedItemResistance beeHatResistance = new NamedItemResistance("bee_hat", 0.5f, 0.5f);

    @Configurable
    @Configurable.Comment("Temperature resistances for the scarf")
    public NamedItemResistance scarfResistance = new NamedItemResistance("scarf", .5f, 0f);

    @Configurable
    @Configurable.Comment("Temperature resistances for the leather apron")
    public NamedItemResistance leatherApronResistance = new NamedItemResistance("leather_apron", 0f, 0f);

    @Configurable
    @Configurable.Comment("Temperature resistances for the hardened leather apron")
    public NamedItemResistance hardenedLeatherApronResistance = new NamedItemResistance("hardened_leather_apron", 0f, 0f);

    @Configurable
    @Configurable.Comment("Temperature resistances for the butcher's apron")
    public NamedItemResistance butchersApronResistance = new NamedItemResistance("butchers_apron", 0f, 0f);

    @Configurable
    @Configurable.Comment("Temperature resistances for the cleric's apron")
    public NamedItemResistance clericsApronResistance = new NamedItemResistance("clerics_apron", 0f, 0f);

    @Configurable
    @Configurable.Comment("Temperature resistances for the fishing apron")
    public NamedItemResistance fishingApronResistance = new NamedItemResistance("fishing_apron", 0f, 0f);

    @Configurable
    @Configurable.Comment("Temperature resistances for the chiton (robe in curios body slot)")
    public NamedItemResistance chitonResistance = new NamedItemResistance("chiton", 0f, 0f);

    @Configurable
    @Configurable.Comment("Temperature resistances for the mason's apron")
    public NamedItemResistance masonsApronResistance = new NamedItemResistance("masons_apron", 0f, 0f);

    @Configurable
    @Configurable.Comment("Temperature resistances for the wool vest")
    public NamedItemResistance woolVestResistance = new NamedItemResistance("wool_vest", .5f, 0f);

    @Configurable
    @Configurable.Comment("Temperature resistances for the taiga clothing set")
    public TaigaSetResistances taigaSetResistances = new TaigaSetResistances();
    
    @Configurable
    @Configurable.Comment("Temperature resistances for the snowy clothing set")
    public SnowySetResistances snowySetResistances = new SnowySetResistances();
    
    @Configurable
    @Configurable.Comment("Temperature resistances for the savanna clothing set")
    public SavannaSetResistances savannaSetResistances = new SavannaSetResistances();
    
    @Configurable
    @Configurable.Comment("Temperature resistances for the swampy clothing set")
    public SwampySetResistances swampySetResistances = new SwampySetResistances();
    
    @Configurable
    @Configurable.Comment("Temperature resistances for the jungle clothing set")
    public JungleSetResistances jungleSetResistances = new JungleSetResistances();
    
    @Configurable
    @Configurable.Comment("Temperature resistances for the desert clothing set")
    public DesertSetResistances desertSetResistances = new DesertSetResistances();

    @Configurable
    @Configurable.Comment("Temperature resistances for the entertainer's clothing set")
    public EntertainersSetResistances entertainersSetResistances = new EntertainersSetResistances();

    public static class TaigaSetResistances extends NamedTemperatureCategory {
        @Configurable 
        public NamedItemResistance hood = new NamedItemResistance("taiga_hood", 1.5f, 0);

        @Configurable 
        public NamedItemResistance coat = new NamedItemResistance("taiga_coat", 3f, 0);

        @Configurable 
        public NamedItemResistance pants = new NamedItemResistance("taiga_pants", 2.5f, 0);

        @Configurable 
        public NamedItemResistance boots = new NamedItemResistance("taiga_boots", .5f, 0);

        public void apply(TemperatureDataProvider provider) {
            hood.apply(provider);
            coat.apply(provider);
            pants.apply(provider);
            boots.apply(provider);
        }
    }
    
    public static class SnowySetResistances extends NamedTemperatureCategory {
        @Configurable 
        public NamedItemResistance hat = new NamedItemResistance("snowy_hat", 1.5f, 0);

        @Configurable 
        public NamedItemResistance hood = new NamedItemResistance("snowy_hood", 1.5f, 0);

        @Configurable 
        public NamedItemResistance coat = new NamedItemResistance("snowy_coat", 3f, 0);

        @Configurable 
        public NamedItemResistance pants = new NamedItemResistance("snowy_pants", 2.5f, 0);

        @Configurable 
        public NamedItemResistance boots = new NamedItemResistance("snowy_boots", .5f, 0);

        public void apply(TemperatureDataProvider provider) {
            hat.apply(provider);
            hood.apply(provider);
            coat.apply(provider);
            pants.apply(provider);
            boots.apply(provider);
        }
    }
    
    public static class SavannaSetResistances extends NamedTemperatureCategory {

        @Configurable 
        public NamedItemResistance crown = new NamedItemResistance("savanna_floral_crown", 0f, 1.5f);

        @Configurable 
        public NamedItemResistance robe = new NamedItemResistance("savanna_robe", 0f, 3f);

        @Configurable 
        public NamedItemResistance pants = new NamedItemResistance("savanna_pants", 0f, 2.5f);

        @Configurable 
        public NamedItemResistance sandals = new NamedItemResistance("savanna_sandals", 0f, .5f);

        public void apply(TemperatureDataProvider provider) {
            crown.apply(provider);
            robe.apply(provider);
            pants.apply(provider);
            sandals.apply(provider);
        }
    }
    
    public static class SwampySetResistances extends NamedTemperatureCategory {

        @Configurable 
        public NamedItemResistance hat = new NamedItemResistance("swampy_hat", 0f, 1.5f);

        @Configurable 
        public NamedItemResistance robe = new NamedItemResistance("swampy_robe", 0f, 3f);

        @Configurable 
        public NamedItemResistance pants = new NamedItemResistance("swampy_pants", 0f, 2.5f);

        @Configurable 
        public NamedItemResistance shoes = new NamedItemResistance("swampy_shoes", 0f, .5f);

        public void apply(TemperatureDataProvider provider) {
            hat.apply(provider);
            robe.apply(provider);
            pants.apply(provider);
            shoes.apply(provider);
        }
    }
    
    public static class JungleSetResistances extends NamedTemperatureCategory {

        @Configurable 
        public NamedItemResistance robe = new NamedItemResistance("jungle_robe", 0f, 3f);

        @Configurable 
        public NamedItemResistance pants = new NamedItemResistance("jungle_pants", 0f, 2.5f);

        @Configurable 
        public NamedItemResistance sandals = new NamedItemResistance("jungle_sandals", 0f, .5f);

        public void apply(TemperatureDataProvider provider) {
            robe.apply(provider);
            pants.apply(provider);
            sandals.apply(provider);
        }
    }
    
    public static class DesertSetResistances extends NamedTemperatureCategory {

        @Configurable 
        public NamedItemResistance hat = new NamedItemResistance("desert_hat", 0f, 1.5f);

        @Configurable 
        public NamedItemResistance robe = new NamedItemResistance("desert_robe", 0f, 3f);

        @Configurable 
        public NamedItemResistance pants = new NamedItemResistance("desert_pants", 0f, 2.5f);

        @Configurable 
        public NamedItemResistance sandals = new NamedItemResistance("desert_sandals", 0f, .5f);

        public void apply(TemperatureDataProvider provider) {
            hat.apply(provider);
            robe.apply(provider);
            pants.apply(provider);
            sandals.apply(provider);
        }
    }
    
    public static class EntertainersSetResistances extends NamedTemperatureCategory {

        @Configurable 
        public NamedItemResistance hat = new NamedItemResistance("entertainers_hat", .5f, .5f);

        @Configurable 
        public NamedItemResistance shirt = new NamedItemResistance("entertainers_shirt", 1f, 1f);

        @Configurable 
        public NamedItemResistance pants = new NamedItemResistance("entertainers_pants", 1f, 1f);

        @Configurable 
        public NamedItemResistance shoes = new NamedItemResistance("entertainers_shoes", .5f, .5f);

        public void apply(TemperatureDataProvider provider) {
            hat.apply(provider);
            shirt.apply(provider);
            pants.apply(provider);
            shoes.apply(provider);
        }
    }
}
