package com.endlessxaura.lso_compatibilities.config.utils;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.ThirstDataProvider;

public interface IThirstCategory {
    /*
        Applies the thirst settings to the provider.
        @param provider: The temperature provider that this uses, which sets the base mod id
        @param appliesTo: the item or blocks this setting is applied to
    */
    public void apply(ThirstDataProvider provider, String ... appliesTo);
}