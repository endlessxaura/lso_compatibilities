package com.endlessxaura.lso_compatibilities.config;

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
    public static ConsumableTemperature hotSoupTemperature = new ConsumableTemperature(TemporaryModifierGroupEnum.DRINK, 2, 3600);

    // Use this to emulate water
    public static ConsumableThirst water = new ConsumableThirst(3, 0);
    public static ConsumableThirst dirtyWater = new ConsumableThirst(3, 0)
        .withEffect(new ConsumableThirst.OnConsume(MobEffectRegistry.THIRST.get(), 300, .75f));
}
