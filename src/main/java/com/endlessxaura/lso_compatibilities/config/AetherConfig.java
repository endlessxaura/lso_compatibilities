package com.endlessxaura.lso_compatibilities.config;
import com.endlessxaura.lso_compatibilities.LSOCompat;
import com.endlessxaura.lso_compatibilities.ModIds;
import com.endlessxaura.lso_compatibilities.config.categories.GlovedArmorSetResistance;
import com.endlessxaura.lso_compatibilities.config.categories.BlockTemperature;
import com.endlessxaura.lso_compatibilities.config.categories.ItemResistance;
import com.endlessxaura.lso_compatibilities.config.categories.NamedBiomeTemperature;
import com.endlessxaura.lso_compatibilities.config.categories.NamedBlockTemperature;
import com.endlessxaura.lso_compatibilities.config.categories.NamedItemResistance;
import com.endlessxaura.lso_compatibilities.config.categories.NamedItemTemperature;
import com.endlessxaura.lso_compatibilities.config.utils.ConfigUtils;

import dev.toma.configuration.config.Config;
import dev.toma.configuration.config.Configurable;

/*
    Provides compatibility between LSO and Aether
*/
@Config(id = LSOCompat.MOD_ID + "." + ModIds.Aether)
public final class AetherConfig {

    // Singleton pattern
    private static AetherConfig instance;

    /** 
     * Retrieves a singleton instance of the config, loading the configuration if needed
     */
    public static AetherConfig get() {
        if (instance == null) {
            instance = ConfigUtils.loadConfig(AetherConfig.class, ModIds.Aether);
        }
        return instance;
    }

    // Configurations
    @Configurable
    @Configurable.Comment("Whether this compatibility option is enabled. Set this to false if you have another compatibility mod you prefer. You can set any individual temperature below to 0 to disable it as well.")
    public boolean enabled = true;
    
    @Configurable 
    @Configurable.Comment("This is the baseline temperature of the aether")
    public float aetherDimensionTemperature = 13f;

    @Configurable 
    @Configurable.Comment("Temperature for the skyroot meadow")
    public NamedBiomeTemperature skyrootMeadowBiome = new NamedBiomeTemperature("skyroot_meadow", 1f);

    @Configurable 
    @Configurable.Comment("Temperature for the skyroot grove")
    public NamedBiomeTemperature skyrootGroveBiome = new NamedBiomeTemperature("skyroot_grove", 0f);

    @Configurable 
    @Configurable.Comment("Temperature for the skyroot woodland")
    public NamedBiomeTemperature skyrootWoodlandBiome = new NamedBiomeTemperature("skyroot_woodland", 0f);

    @Configurable 
    @Configurable.Comment("Temperature for the skyroot forest")
    public NamedBiomeTemperature skyrootForestBiome = new NamedBiomeTemperature("skyroot_forest", 0f);

    @Configurable
    @Configurable.Comment("Temperature resistances for the zanite armor set")
    public GlovedArmorSetResistance zaniteArmorResistances = new GlovedArmorSetResistance(
        "zanite",
        new ItemResistance(0.5f, 0f),
        new ItemResistance(1f, 0f),
        new ItemResistance(1f, 0f),
        new ItemResistance(0.5f, 0f),
        new ItemResistance(0.25f, 0f)
    );
    
    @Configurable
    @Configurable.Comment("Temperature resistances for the gravitite armor set")
    public GlovedArmorSetResistance gravititeArmorResistances = new GlovedArmorSetResistance(
        "gravitite",
        new ItemResistance(0.5f, 0f),
        new ItemResistance(1f, 0f),
        new ItemResistance(1f, 0f),
        new ItemResistance(0.5f, 0f),
        new ItemResistance(0.25f, 0f)
    );
    
    @Configurable
    @Configurable.Comment("Temperature resistances for the neptune armor set")
    public GlovedArmorSetResistance neptuneArmorResistances = new GlovedArmorSetResistance(
        "neptune",
        new ItemResistance(1f, 0f),
        new ItemResistance(2f, 0f),
        new ItemResistance(2f, 0f),
        new ItemResistance(1f, 0f),
        new ItemResistance(0.5f, 0f)
    );
    
    @Configurable
    @Configurable.Comment("Temperature resistances for the valkyrie armor set")
    public GlovedArmorSetResistance valkyrieArmorResistances = new GlovedArmorSetResistance(
        "valkyrie",
        new ItemResistance(0.5f, 0.5f),
        new ItemResistance(1.5f, 1.5f),
        new ItemResistance(1f, 1f),
        new ItemResistance(0.5f, 0.5f),
        new ItemResistance(0.25f, 0.25f)
    );
    
    @Configurable
    @Configurable.Comment("Temperature resistances for the phoenix armor set")
    public GlovedArmorSetResistance phoenixArmorResistances = new GlovedArmorSetResistance(
        "phoenix",
        new ItemResistance(0.5f, 1f),
        new ItemResistance(1f, 2f),
        new ItemResistance(1f, 2f),
        new ItemResistance(0.5f, 1f),
        new ItemResistance(0.25f, 0.5f)
    );
    
    @Configurable
    @Configurable.Comment("Temperature resistances for the obsidian armor set")
    public GlovedArmorSetResistance obsidianArmorResistances = new GlovedArmorSetResistance(
        "obsidian",
        new ItemResistance(0.5f, 1f),
        new ItemResistance(1f, 2f),
        new ItemResistance(1f, 2f),
        new ItemResistance(0.5f, 1f),
        new ItemResistance(0.25f, 0.5f)
    );

    @Configurable
    @Configurable.Comment("Temperature resistance for leather gloves")
    public NamedItemResistance leatherGloveResistances = new NamedItemResistance("leather_gloves", 0.25f, 0);

    @Configurable
    @Configurable.Comment("Temperature resistance for iron gloves")
    public NamedItemResistance ironGloveResistances = new NamedItemResistance("iron_gloves", 0f, 0.25f);
    
    @Configurable
    @Configurable.Comment("Temperature resistance for golden gloves")
    public NamedItemResistance goldenGloveResistances = new NamedItemResistance("golden_gloves", 0.25f, 0f);
    
    @Configurable
    @Configurable.Comment("Temperature resistance for diamond gloves")
    public NamedItemResistance diamondGloveResistances = new NamedItemResistance("diamond_gloves", 0f, 0.5f);
    
    @Configurable
    @Configurable.Comment("Temperature resistance for netherite gloves")
    public NamedItemResistance netheriteGloveResistances = new NamedItemResistance("netherite_gloves", 0.5f, 0.5f);

    @Configurable
    @Configurable.Comment("Temperature resistances for the sentry boots")
    public NamedItemResistance sentryBootResistance = new NamedItemResistance("sentry_boots", 0.5f, 0); 

    @Configurable
    @Configurable.Comment("Temperature resistance for all basic capes")
    public ItemResistance basicCapeResistance = new ItemResistance(0.5f, 0.5f);


    @Configurable
    @Configurable.Comment("Temperature resistance for the agility cape")
    public NamedItemResistance agilityCapeResistance = new NamedItemResistance("agility_cape", 0.5f, 0.5f);


    @Configurable
    @Configurable.Comment("Temperature resistance for the swet cape")
    public NamedItemResistance swetCapeResistance = new NamedItemResistance("swet_cape", 0.5f, 0.5f);


    @Configurable
    @Configurable.Comment("Temperature resistance for the invisibility cloak")
    public NamedItemResistance invisibilityCloakResistance = new NamedItemResistance("invisibility_cloak", 0.5f, 0.5f);


    @Configurable
    @Configurable.Comment("Temperature resistance for the valkyrie cape")
    public NamedItemResistance valkyrieCapeResistance = new NamedItemResistance("valkyrie_cape", 0.5f, 0.5f);

    @Configurable 
    @Configurable.Comment("Freezer block temperature at rest and when lit")
    public NamedBlockTemperature freezerBlock = new NamedBlockTemperature("freezer", 0f, new String[] {"lit,true,-6"});

    @Configurable 
    @Configurable.Comment("Sun altar temperature at rest")
    public NamedBlockTemperature sunAltar = new NamedBlockTemperature("sun_altar", 1f);

    @Configurable
    @Configurable.Comment("The temperature of the ambrosium torch when held")
    public NamedItemTemperature ambrosiumTorch = new NamedItemTemperature("ambrosium_torch", 1f);

    @Configurable
    @Configurable.Comment("Temperature of icestone, including stairs, slabs, and walls")
    public BlockTemperature icestoneTemperature = new BlockTemperature(-1f);

    @Configurable
    @Configurable.Comment("Temperature of hellfire stone and related blocks")
    public BlockTemperature hellfireTemperature = new BlockTemperature(1f);

    @Configurable
    @Configurable.Comment("Temperature of cold aercloud")
    public NamedBlockTemperature coldAercloudTemperature = new NamedBlockTemperature("cold_aercloud", -1f);

    @Configurable
    @Configurable.Comment("Temperature of blue aercloud")
    public NamedBlockTemperature blueAercloudTemperature = new NamedBlockTemperature("blue_aercloud", 0f);

    @Configurable
    @Configurable.Comment("Temperature of golden aercloud")
    public NamedBlockTemperature goldenAercloudTemperature = new NamedBlockTemperature("golden_aercloud", 1);
}
