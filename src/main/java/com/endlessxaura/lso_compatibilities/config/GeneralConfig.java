package com.endlessxaura.lso_compatibilities.config;

import com.endlessxaura.lso_compatibilities.config.categories.ItemThirst;

public class GeneralConfig {

    // All raw fruit uses this, e.g. berries, apples, etc
    public static ItemThirst fruit = new ItemThirst(2, .5f);

    // Use this for all potions
    public static ItemThirst potion = new ItemThirst(
        6, 
        1.5f, 
        new ItemThirst.State[] { 
            new ItemThirst.State("Potion", "minecraft:empty", 0, 0)
        }
    );
}
