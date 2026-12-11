package com.endlessxaura.lso_compatibilities.config;
import com.endlessxaura.lso_compatibilities.StandardNames;
import com.endlessxaura.lso_compatibilities.config.categories.BlockTemperature;
import com.endlessxaura.lso_compatibilities.config.categories.ItemResistance;
import com.endlessxaura.lso_compatibilities.config.categories.NamedArmorSetResistance;
import com.endlessxaura.lso_compatibilities.config.categories.NamedBlockTemperature;
import com.endlessxaura.lso_compatibilities.config.categories.NamedDimensionTemperature;
import com.endlessxaura.lso_compatibilities.config.categories.NamedItemResistance;
import com.endlessxaura.lso_compatibilities.config.categories.NamedItemTemperature;

/*
    Provides compatibility between LSO and Aether
*/
public final class AetherConfig {
    public NamedDimensionTemperature aetherDimensionTemperature = new NamedDimensionTemperature("the_aether", 13f);
    public NamedArmorSetResistance zaniteArmorResistances = new NamedArmorSetResistance("zanite")
        .withPiece(StandardNames.Helmet, .5f, 0f)
        .withPiece(StandardNames.Chestplate, 1f, 0f)
        .withPiece(StandardNames.Leggings, 1f, 0f)
        .withPiece(StandardNames.Boots, .5f, 0f)
        .withPiece(StandardNames.Gloves, .25f, 0f);
    public NamedArmorSetResistance gravititeArmorResistances = new NamedArmorSetResistance("gravitite")
        .withPiece(StandardNames.Helmet, .5f, 0f)
        .withPiece(StandardNames.Chestplate, 1f, 0f)
        .withPiece(StandardNames.Leggings, 1f, 0f)
        .withPiece(StandardNames.Boots, .5f, 0f)
        .withPiece(StandardNames.Gloves, .25f, 0f);
    public NamedArmorSetResistance neptuneArmorResistances = new NamedArmorSetResistance("neptune")
        .withPiece(StandardNames.Helmet, 1f, 0f)
        .withPiece(StandardNames.Chestplate, 2f, 0f)
        .withPiece(StandardNames.Leggings, 2f, 0f)
        .withPiece(StandardNames.Boots, 1f, 0f)
        .withPiece(StandardNames.Gloves, .5f, 0f);
    public NamedArmorSetResistance valkyrieArmorResistances = new NamedArmorSetResistance("valkyrie")
        .withPiece(StandardNames.Helmet, .5f, .5f)
        .withPiece(StandardNames.Chestplate, 1.5f, 1.5f)
        .withPiece(StandardNames.Leggings, 1f, 1f)
        .withPiece(StandardNames.Boots, .5f, .5f)
        .withPiece(StandardNames.Gloves, .25f, .25f);
    public NamedArmorSetResistance phoenixArmorResistances = new NamedArmorSetResistance("phoenix")
        .withPiece(StandardNames.Helmet, .5f, 1f)
        .withPiece(StandardNames.Chestplate, 1f, 2f)
        .withPiece(StandardNames.Leggings, 1f, 2f)
        .withPiece(StandardNames.Boots, .5f, 1f)
        .withPiece(StandardNames.Gloves, .25f, .5f);
    public NamedArmorSetResistance obsidianArmorResistances = new NamedArmorSetResistance("obsidian")
        .withPiece(StandardNames.Helmet, .5f, 1f)
        .withPiece(StandardNames.Chestplate, 1f, 2f)
        .withPiece(StandardNames.Leggings, 1f, 2f)
        .withPiece(StandardNames.Boots, .5f, 1f)
        .withPiece(StandardNames.Gloves, .25f, .5f);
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
    public NamedBlockTemperature freezerBlock = new NamedBlockTemperature("freezer", 0f)
        .withState("lit", "true", -6);
    public NamedBlockTemperature sunAltar = new NamedBlockTemperature("sun_altar", 1f);
    public NamedItemTemperature ambrosiumTorch = new NamedItemTemperature("ambrosium_torch", 1f);
    public BlockTemperature icestoneTemperature = new BlockTemperature(-1f);
    public BlockTemperature hellfireTemperature = new BlockTemperature(1f);
    public NamedBlockTemperature coldAercloudTemperature = new NamedBlockTemperature("cold_aercloud", -1f);
    public NamedBlockTemperature blueAercloudTemperature = new NamedBlockTemperature("blue_aercloud", 0f);
    public NamedBlockTemperature goldenAercloudTemperature = new NamedBlockTemperature("golden_aercloud", 1);
}
