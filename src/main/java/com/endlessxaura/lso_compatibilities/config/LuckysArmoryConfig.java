package com.endlessxaura.lso_compatibilities.config;

import com.endlessxaura.lso_compatibilities.LSOCompat;
import com.endlessxaura.lso_compatibilities.ModIds;
import com.endlessxaura.lso_compatibilities.config.categories.ArmorSetResistance;
import com.endlessxaura.lso_compatibilities.config.categories.ItemResistance;
import com.endlessxaura.lso_compatibilities.config.utils.ConfigUtils;

import dev.toma.configuration.config.Config;
import dev.toma.configuration.config.Configurable;

/*
    Provides compatibility between LSO and Lucky's Armory
*/
@Config(id = LSOCompat.MOD_ID + "." + ModIds.LuckysArmory)
public class LuckysArmoryConfig {

    // Singleton pattern
    private static LuckysArmoryConfig instance;
    
    /** 
     * Retrieves a singleton instance of the config, loading the configuration if needed
     */
    public static LuckysArmoryConfig get() {
        if (instance == null) {
            instance = ConfigUtils.loadConfig(LuckysArmoryConfig.class, ModIds.LuckysArmory);
        }
        return instance;
    }

    // // Configuration
    @Configurable
    @Configurable.Comment("Whether this compatibility option is enabled. Set this to false if you have another compatibility mod you prefer. You can set any individual temperature below to 0 to disable it as well.")
    public boolean enabled = true;

    @Configurable
    @Configurable.Comment("Temperature resistances for the heavy iron armor set")
    public ArmorSetResistance heavyIronArmorResistances = new ArmorSetResistance(
        "heavy_iron", 
        new ItemResistance(0, 0.75f),
        new ItemResistance(0, 1.25f),
        new ItemResistance(0, 1.25f),
        new ItemResistance(0, 0.75f)
    );
    
    @Configurable
    @Configurable.Comment("Temperature resistances for the heavy golden armor set")
    public ArmorSetResistance heavyGoldenArmorResistances = new ArmorSetResistance(
        "heavy_golden", 
        new ItemResistance(0.75f, 0),
        new ItemResistance(1.25f, 0),
        new ItemResistance(1.25f, 0),
        new ItemResistance(0.75f, 0)
    );
    
    @Configurable
    @Configurable.Comment("Temperature resistances for the heavy diamond armor set")
    public ArmorSetResistance heavyDiamondArmorResistances = new ArmorSetResistance(
        "heavy_diamond", 
        new ItemResistance(0, 0.75f),
        new ItemResistance(0, 1.75f),
        new ItemResistance(0, 1.25f),
        new ItemResistance(0, 1.25f)
    );
    
    @Configurable
    @Configurable.Comment("Temperature resistances for the heavy netherite armor set")
    public ArmorSetResistance heavyNetheriteArmorResistances = new ArmorSetResistance(
        "heavy_netherite", 
        new ItemResistance(1.25f, 0f),
        new ItemResistance(2.25f, 0f),
        new ItemResistance(1.75f, 0f),
        new ItemResistance(1.75f, 0f)
    );

    @Configurable
    @Configurable.Comment("Temperature resistances for the light iron armor set")
    public ArmorSetResistance lightIronArmorResistances = new ArmorSetResistance(
        "light_iron", 
        new ItemResistance(0, 0.25f),
        new ItemResistance(0, .75f),
        new ItemResistance(0, .75f),
        new ItemResistance(0, .25f)
    );
    
    @Configurable
    @Configurable.Comment("Temperature resistances for the light golden armor set")
    public ArmorSetResistance lightGoldenArmorResistances = new ArmorSetResistance(
        "light_golden", 
        new ItemResistance(0.25f, 0),
        new ItemResistance(.75f, 0),
        new ItemResistance(.75f, 0),
        new ItemResistance(0.25f, 0)
    );
    
    @Configurable
    @Configurable.Comment("Temperature resistances for the light diamond armor set")
    public ArmorSetResistance lightDiamondArmorResistances = new ArmorSetResistance(
        "light_diamond", 
        new ItemResistance(0, 0.25f),
        new ItemResistance(0, 1.25f),
        new ItemResistance(0, .75f),
        new ItemResistance(0, .75f)
    );
    
    @Configurable
    @Configurable.Comment("Temperature resistances for the light netherite armor set")
    public ArmorSetResistance lightNetheriteArmorResistances = new ArmorSetResistance(
        "light_netherite", 
        new ItemResistance(.75f, 0f),
        new ItemResistance(1.75f, 0f),
        new ItemResistance(1.25f, 0f),
        new ItemResistance(1.25f, 0f)
    );
}
