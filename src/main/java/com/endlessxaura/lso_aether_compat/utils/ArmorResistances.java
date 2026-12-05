package com.endlessxaura.lso_aether_compat.utils;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.TemperatureDataProvider;

public class ArmorResistances {
    public enum ResistanceType {
        COLD,
        HEAT,
        BOTH
    }

    public enum ResistanceSize {
        SMALL,  // Totals 3 degrees, iron is small
        MEDIUM, // Totals 3.5 degrees, leather is medium
        LARGE,  // Totals 4 degrees, diamond is (kinda) large
        XL     // Totals 6 degrees, netherite is (kinda) XL
    }
    
    /*
    Provides cold resistances to a set of armors
    @param provider The TemperatureDataProvider instance to use for generating the resistances
    @param material The material of the armor
    @param type The type of resistance to generate (COLD, HEAT, or BOTH)
    @param size The size of the resistance tier (SMALL, MEDIUM, LARGE, XL)
    */
    public static void generate(TemperatureDataProvider provider, String material, ResistanceType type, ResistanceSize size) {
        if (type == ResistanceType.HEAT || type == ResistanceType.BOTH) {
            provider.item(material + "_helmet").heatResistance(helmetResistance(size));
            provider.item(material + "_chestplate").heatResistance(chestplateResistance(size));
            provider.item(material + "_leggings").heatResistance(leggingsResistance(size));
            provider.item(material + "_boots").heatResistance(bootsResistance(size));
        }
        if (type == ResistanceType.COLD || type == ResistanceType.BOTH) {
            provider.item(material + "_helmet").coldResistance(helmetResistance(size));
            provider.item(material + "_chestplate").coldResistance(chestplateResistance(size));
            provider.item(material + "_leggings").coldResistance(leggingsResistance(size));
            provider.item(material + "_boots").coldResistance(bootsResistance(size));
        }
    }

    private static float helmetResistance(ResistanceSize size) {
        switch (size) {
            case SMALL:
                return 0.5f;
            case MEDIUM:
                return 0.5f;
            case LARGE:
                return 0.5f;
            case XL:
                return 1.0f;
            default:
                return 0.0f;
        }
    }

    private static float chestplateResistance(ResistanceSize size) {
        switch (size) {
            case SMALL:
                return 1.0f;
            case MEDIUM:
                return 1.5f;
            case LARGE:
                return 1.5f;
            case XL:
                return 2.0f;
            default:
                return 0.0f;
        }
    }

    private static float leggingsResistance(ResistanceSize size) {
        switch (size) {
            case SMALL:
                return 1.0f;
            case MEDIUM:
                return 1.0f;
            case LARGE:
                return 1.5f;
            case XL:
                return 2.0f;
            default:
                return 0.0f;
        }
    }

    private static float bootsResistance(ResistanceSize size) {
        switch (size) {
            case SMALL:
                return 0.5f;
            case MEDIUM:
                return 0.5f;
            case LARGE:
                return 0.5f;
            case XL:
                return 1.0f;
            default:
                return 0.0f;
        }
    }
}
