package com.endlessxaura.lso_compatibilities.config;

import com.endlessxaura.lso_compatibilities.LSOCompat;
import com.endlessxaura.lso_compatibilities.ModIds;
import com.endlessxaura.lso_compatibilities.config.categories.GlovedArmorSetResistance;
import com.endlessxaura.lso_compatibilities.config.categories.ItemResistance;
import com.endlessxaura.lso_compatibilities.config.categories.NamedBiomeTemperature;
import com.endlessxaura.lso_compatibilities.config.categories.NamedItemResistance;
import com.endlessxaura.lso_compatibilities.config.utils.ConfigUtils;

import dev.toma.configuration.config.Config;
import dev.toma.configuration.config.Configurable;

/*
    Provides compatibility between LSO and Deep Aether
*/
@Config(id = LSOCompat.MOD_ID + "." + ModIds.DeepAether)
public class DeepAetherConfig {

    // Singleton pattern
    private static DeepAetherConfig instance;
    
    /** 
     * Retrieves a singleton instance of the config, loading the configuration if needed
     */
    public static DeepAetherConfig get() {
        if (instance == null) {
            instance = ConfigUtils.loadConfig(DeepAetherConfig.class, ModIds.DeepAether);
        }
        return instance;
    }

    // Configurations
    @Configurable
    @Configurable.Comment("Whether this compatibility option is enabled. Set this to false if you have another compatibility mod you prefer.")
    public boolean enabled = true;
    
    @Configurable
    @Configurable.Comment("Temperature for the cloud biome")
    public NamedBiomeTemperature cloudBiome = new NamedBiomeTemperature("cloud", -1f);

    @Configurable 
    @Configurable.Comment("Temperature for the aerlavender fields")
    public NamedBiomeTemperature aerlanvenderFieldsBiome = new NamedBiomeTemperature("aerlavender_fields", 1f);

    @Configurable 
    @Configurable.Comment("Temperature for the aerglow forest")
    public NamedBiomeTemperature aerglowForestBiome = new NamedBiomeTemperature("aerglow_forest", 0f);

    @Configurable 
    @Configurable.Comment("Temperature for the blue aerglow forest")
    public NamedBiomeTemperature blueAerglowForestBiome = new NamedBiomeTemperature("blue_aerglow_forest", 0f);

    @Configurable 
    @Configurable.Comment("Temperature for the mystic aerglow forest")
    public NamedBiomeTemperature mysticAerglowForestBiome = new NamedBiomeTemperature("mystic_aerglow_forest", 0f);

    @Configurable 
    @Configurable.Comment("Temperature for the golden heights")
    public NamedBiomeTemperature goldenHeightsBiome = new NamedBiomeTemperature("golden_heights", 1f);

    @Configurable 
    @Configurable.Comment("Temperature for the golden grove")
    public NamedBiomeTemperature goldenGroveBiome = new NamedBiomeTemperature("golden_grove", 1f);

    @Configurable 
    @Configurable.Comment("Temperature for the luminscent forest")
    public NamedBiomeTemperature luminscentForestBiome = new NamedBiomeTemperature("luminescent_forest", 0f);

    @Configurable 
    @Configurable.Comment("Temperature for the yagwoodSwamp")
    public NamedBiomeTemperature yagwoodSwampBiome = new NamedBiomeTemperature("yagroot_swamp", -1f);

    @Configurable
    @Configurable.Comment("Temperature resistances for the skyjade armor set")
    public GlovedArmorSetResistance skyjadeArmorResistances = new GlovedArmorSetResistance(
        "skyjade",
        new ItemResistance(0.5f, 0f),
        new ItemResistance(1f, 0f),
        new ItemResistance(1f, 0f),
        new ItemResistance(0.5f, 0f),
        new ItemResistance(0.25f, 0f)
    );
    
    @Configurable
    @Configurable.Comment("Temperature resistances for the stratus armor set")
    public GlovedArmorSetResistance stratusArmorResistances = new GlovedArmorSetResistance(
        "stratus",
        new ItemResistance(1f, 0.5f),
        new ItemResistance(2f, 1f),
        new ItemResistance(2f, 1f),
        new ItemResistance(1f, 0.5f),
        new ItemResistance(0.5f, 0.25f)
    );
    
    @Configurable
    @Configurable.Comment("Temperature resistances for the stormforged armor set")
    public GlovedArmorSetResistance stormforgedArmorResistances = new GlovedArmorSetResistance(
        "stormforged",
        new ItemResistance(0.5f, 0.5f),
        new ItemResistance(1.5f, 1.5f),
        new ItemResistance(1f, 1f),
        new ItemResistance(0.5f, 0.5f),
        new ItemResistance(0.25f, 0.25f)
    );

    @Configurable
    @Configurable.Comment("Temperature fluctuations from holding the sun core")
    public NamedItemResistance sunCoreTemp = new NamedItemResistance("sun_core", 0, 2f);

    @Configurable
    @Configurable.Comment("Temperature fluctuations from holding the afterburner, which is made of the sun core")
    public NamedItemResistance afterburnerTemp = new NamedItemResistance("afterburner", 0, 2f);

    @Configurable
    @Configurable.Comment("Temperature resistance for the cloud cape")
    public NamedItemResistance cloudCapeResistance = new NamedItemResistance("cloud_cape", 0.5f, 0.5f);
}
