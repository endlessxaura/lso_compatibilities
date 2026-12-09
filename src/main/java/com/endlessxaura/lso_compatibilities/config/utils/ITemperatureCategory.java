package com.endlessxaura.lso_compatibilities.config.utils;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

/*
    A category that can be applied to a data provider
*/
public interface ITemperatureCategory {
    public void apply(TemperatureDataProvider provider, String appliesTo);
}
