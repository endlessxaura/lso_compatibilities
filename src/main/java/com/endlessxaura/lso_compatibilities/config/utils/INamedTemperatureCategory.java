package com.endlessxaura.lso_compatibilities.config.utils;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

/*
    A category that includes the name of the objects affected and can be applied to a data provider
*/
public interface INamedTemperatureCategory {
    /*
        Applies the temperature settings to the named item within a provider
        @param provider: The temperature provider that this uses, which sets the base mod id
    */
    public void apply(TemperatureDataProvider provider);
}
