package com.endlessxaura.lso_compatibilities.config.categories;

import com.endlessxaura.lso_compatibilities.config.utils.IThirstCategory;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.ThirstDataProvider;

public class ItemThirst implements IThirstCategory {
    public int hydration;
    public float saturation;

    public ItemThirst(int hydration, float saturation) {
        this.hydration = hydration;
        this.saturation = saturation;
    }

    public void apply(ThirstDataProvider provider, String appliesTo) {
        provider.consumable(appliesTo).addThirst(
            provider.thirstData(hydration, saturation)
        );
    }
}
