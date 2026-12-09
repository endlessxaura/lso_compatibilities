package com.endlessxaura.lso_compatibilities.config.utils;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

/*
    A category that includes the name of the objects affected and can be applied to a data provider
*/
public interface INamedTemperatureCategory {
    public void apply(TemperatureDataProvider provider);
}
