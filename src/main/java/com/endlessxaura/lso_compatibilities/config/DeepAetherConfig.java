package com.endlessxaura.lso_compatibilities.config;

import com.endlessxaura.lso_compatibilities.LSOCompat;
import com.endlessxaura.lso_compatibilities.ModIds;
import com.endlessxaura.lso_compatibilities.config.categories.ArmorSetResistance;
import com.endlessxaura.lso_compatibilities.config.categories.ItemResistance;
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
    @Configurable.Comment("Temperature resistances for the skyjade armor set")
    public ArmorSetResistance skyjadeArmorResistances = new ArmorSetResistance(
        "skyjade",
        new ItemResistance(0.5f, 0f),
        new ItemResistance(1f, 0f),
        new ItemResistance(1f, 0f),
        new ItemResistance(0.5f, 0f),
        new ItemResistance(0.25f, 0f)
    );
    
    @Configurable
    @Configurable.Comment("Temperature resistances for the stratus armor set")
    public ArmorSetResistance stratusArmorResistances = new ArmorSetResistance(
        "stratus",
        new ItemResistance(1f, 0.5f),
        new ItemResistance(2f, 1f),
        new ItemResistance(2f, 1f),
        new ItemResistance(1f, 0.5f),
        new ItemResistance(0.5f, 0.25f)
    );
    
    @Configurable
    @Configurable.Comment("Temperature resistances for the stormforged armor set")
    public ArmorSetResistance stormforgedArmorResistances = new ArmorSetResistance(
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
