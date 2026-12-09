package com.endlessxaura.lso_compatibilities.config;
import com.endlessxaura.lso_compatibilities.config.categories.GlovedArmorSetResistance;
import com.endlessxaura.lso_compatibilities.config.categories.BlockTemperature;
import com.endlessxaura.lso_compatibilities.config.categories.ItemResistance;
import com.endlessxaura.lso_compatibilities.config.categories.NamedBiomeTemperature;
import com.endlessxaura.lso_compatibilities.config.categories.NamedBlockTemperature;
import com.endlessxaura.lso_compatibilities.config.categories.NamedDimensionTemperature;
import com.endlessxaura.lso_compatibilities.config.categories.NamedItemResistance;
import com.endlessxaura.lso_compatibilities.config.categories.NamedItemTemperature;
import com.endlessxaura.lso_compatibilities.config.categories.NamedItemThirst;

/*
    Provides compatibility between LSO and Aether
*/
public final class AetherConfig {
    public NamedDimensionTemperature aetherDimensionTemperature = new NamedDimensionTemperature("aether", 13f);
    public NamedBiomeTemperature skyrootMeadowBiome = new NamedBiomeTemperature("skyroot_meadow", 1f);
    public NamedBiomeTemperature skyrootGroveBiome = new NamedBiomeTemperature("skyroot_grove", 0f);
    public NamedBiomeTemperature skyrootWoodlandBiome = new NamedBiomeTemperature("skyroot_woodland", 0f);
    public NamedBiomeTemperature skyrootForestBiome = new NamedBiomeTemperature("skyroot_forest", 0f);
    public GlovedArmorSetResistance zaniteArmorResistances = new GlovedArmorSetResistance(
        "zanite",
        new ItemResistance(0.5f, 0f),
        new ItemResistance(1f, 0f),
        new ItemResistance(1f, 0f),
        new ItemResistance(0.5f, 0f),
        new ItemResistance(0.25f, 0f)
    );
    public GlovedArmorSetResistance gravititeArmorResistances = new GlovedArmorSetResistance(
        "gravitite",
        new ItemResistance(0.5f, 0f),
        new ItemResistance(1f, 0f),
        new ItemResistance(1f, 0f),
        new ItemResistance(0.5f, 0f),
        new ItemResistance(0.25f, 0f)
    );
    public GlovedArmorSetResistance neptuneArmorResistances = new GlovedArmorSetResistance(
        "neptune",
        new ItemResistance(1f, 0f),
        new ItemResistance(2f, 0f),
        new ItemResistance(2f, 0f),
        new ItemResistance(1f, 0f),
        new ItemResistance(0.5f, 0f)
    );
    public GlovedArmorSetResistance valkyrieArmorResistances = new GlovedArmorSetResistance(
        "valkyrie",
        new ItemResistance(0.5f, 0.5f),
        new ItemResistance(1.5f, 1.5f),
        new ItemResistance(1f, 1f),
        new ItemResistance(0.5f, 0.5f),
        new ItemResistance(0.25f, 0.25f)
    );
    public GlovedArmorSetResistance phoenixArmorResistances = new GlovedArmorSetResistance(
        "phoenix",
        new ItemResistance(0.5f, 1f),
        new ItemResistance(1f, 2f),
        new ItemResistance(1f, 2f),
        new ItemResistance(0.5f, 1f),
        new ItemResistance(0.25f, 0.5f)
    );
    public GlovedArmorSetResistance obsidianArmorResistances = new GlovedArmorSetResistance(
        "obsidian",
        new ItemResistance(0.5f, 1f),
        new ItemResistance(1f, 2f),
        new ItemResistance(1f, 2f),
        new ItemResistance(0.5f, 1f),
        new ItemResistance(0.25f, 0.5f)
    );
    public NamedItemResistance leatherGloveResistances = new NamedItemResistance("leather_gloves", 0.25f, 0);
    public NamedItemResistance ironGloveResistances = new NamedItemResistance("iron_gloves", 0f, 0.25f);
    public NamedItemResistance goldenGloveResistances = new NamedItemResistance("golden_gloves", 0.25f, 0f);
    public NamedItemResistance diamondGloveResistances = new NamedItemResistance("diamond_gloves", 0f, 0.5f);
    public NamedItemResistance netheriteGloveResistances = new NamedItemResistance("netherite_gloves", 0.5f, 0.5f);
    public NamedItemResistance sentryBootResistance = new NamedItemResistance("sentry_boots", 0.5f, 0); 
    public ItemResistance basicCapeResistance = new ItemResistance(0.5f, 0.5f);
    public NamedItemResistance agilityCapeResistance = new NamedItemResistance("agility_cape", 0.5f, 0.5f);
    public NamedItemResistance swetCapeResistance = new NamedItemResistance("swet_cape", 0.5f, 0.5f);
    public NamedItemResistance invisibilityCloakResistance = new NamedItemResistance("invisibility_cloak", 0.5f, 0.5f);
    public NamedItemResistance valkyrieCapeResistance = new NamedItemResistance("valkyrie_cape", 0.5f, 0.5f);
    public NamedBlockTemperature freezerBlock = new NamedBlockTemperature("freezer", 0f, new String[] {"lit,true,-6"});
    public NamedBlockTemperature sunAltar = new NamedBlockTemperature("sun_altar", 1f);
    public NamedItemTemperature ambrosiumTorch = new NamedItemTemperature("ambrosium_torch", 1f);
    public BlockTemperature icestoneTemperature = new BlockTemperature(-1f);
    public BlockTemperature hellfireTemperature = new BlockTemperature(1f);
    public NamedBlockTemperature coldAercloudTemperature = new NamedBlockTemperature("cold_aercloud", -1f);
    public NamedBlockTemperature blueAercloudTemperature = new NamedBlockTemperature("blue_aercloud", 0f);
    public NamedBlockTemperature goldenAercloudTemperature = new NamedBlockTemperature("golden_aercloud", 1);
    public NamedItemThirst blueberry = new NamedItemThirst("blue_berry", 2, .5f);
    public NamedItemThirst enchantedBerry = new NamedItemThirst("enchanted_berry", 2, .5f);
}
