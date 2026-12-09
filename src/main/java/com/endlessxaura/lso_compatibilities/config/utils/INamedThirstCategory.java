package com.endlessxaura.lso_compatibilities.config.utils;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.ThirstDataProvider;

public interface INamedThirstCategory {
    /*
        Applies the thirst settings to the named item within a provider
        @param provider: The temperature provider that this uses, which sets the base mod id
    */
    public void apply(ThirstDataProvider provider);
}
