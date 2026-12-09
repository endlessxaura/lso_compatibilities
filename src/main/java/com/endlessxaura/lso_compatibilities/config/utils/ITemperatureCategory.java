package com.endlessxaura.lso_compatibilities.config.utils;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

/*
    A category that can be applied to a data provider
*/
public interface ITemperatureCategory {

    /*
        Applies the temperature settings to the provider.
        @param provider The temperature provider that this uses, which sets the base mod id
        @param appliesTo the item or blocks this setting is applied to
    */
    public void apply(TemperatureDataProvider provider, String ... appliesTo);
}
