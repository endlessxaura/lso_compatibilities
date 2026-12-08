package com.endlessxaura.lso_compatibilities.config.utils;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

public abstract class TemperatureCategory {
    public abstract void apply(TemperatureDataProvider provider, String appliesTo);
}
