package com.endlessxaura.lso_compatibilities.config.categories;

import java.util.HashMap;
import java.util.Map;

import com.endlessxaura.lso_compatibilities.config.utils.ITemperatureCategory;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

/*
    A category for the resistances an armor set defined by material, 
    e.g. material = zanite -> zanite_helmet, zanite_chestplate, zanite_leggings, and zanite_boots. 
*/
public class ArmorSetResistance implements ITemperatureCategory {
    private Map<String, ItemResistance> resistances = new HashMap<>();

    public ArmorSetResistance() {
    }

    /*
     * Gets the stored resistances within this armor set
     */
    public Map<String, ItemResistance> getPieces() {
        return resistances; // TOOD: should clone here
    }

    /*
     * Sets a piece of armor within this set to have that resistance
     * 
     * @param name: the name of the piece, e.g. "chestplate"
     * 
     * @param cold: the amount of cold resistance
     * 
     * @param heat: the amount fo heat resistance
     */
    public ArmorSetResistance withPiece(String name, float cold, float heat) {
        resistances.put(name, new ItemResistance(cold, heat));
        return this;
    }

    /*
     * Applies the resistances across the armor set. Again, they must have standard
     * Minecraft names.
     */
    public void apply(TemperatureDataProvider provider, String... materials) {
        for (String material : materials) {
            for (String key : resistances.keySet()) {
                resistances.get(key).apply(provider, material + "_" + key);
            }
        }
    }
}