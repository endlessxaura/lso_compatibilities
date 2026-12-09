package com.endlessxaura.lso_compatibilities.config.categories;

import com.endlessxaura.lso_compatibilities.config.utils.INamedThirstCategory;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.ThirstDataProvider;

public class NamedItemThirst extends ItemThirst implements INamedThirstCategory {
    String itemName;

    public NamedItemThirst(String itemName, int hydration, float saturation) {
        super(hydration, saturation);
        this.itemName = itemName;
    }
    
    public void apply(ThirstDataProvider provider) {
        super.apply(provider, itemName);
    }
}
