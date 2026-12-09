package com.endlessxaura.lso_compatibilities.config.categories;

import com.endlessxaura.lso_compatibilities.config.utils.IThirstCategory;

import sfiomn.legendarysurvivaloverhaul.api.data.providers.ThirstDataProvider;

public class ItemThirst implements IThirstCategory {
    public int hydration;
    public float saturation;
    public State[] states = new State[0];

    public ItemThirst(int hydration, float saturation) {
        this.hydration = hydration;
        this.saturation = saturation;
    }

    public ItemThirst(int hydration, float saturation, State[] states) {
        this.hydration = hydration;
        this.saturation = saturation;
        this.states = states;
    }

    public void apply(ThirstDataProvider provider, String ... appliesTo) {
        for (String appliedTo : appliesTo) {
            if (hydration != 0 || saturation != 0) {
                provider.consumable(appliedTo).addThirst(
                    provider.thirstData(hydration, saturation)
                );
            }
            for (State state : states) {
                if (state.hydration != 0 || state.saturation != 0) {
                    provider.consumable(appliedTo).addThirst(
                        provider.thirstData(state.hydration, state.saturation)
                            .addProperty(state.stateName, state.stateValue)
                    );
                }
            }
        }
    }

    public static class State  {
        String stateName;
        String stateValue;
        int hydration;
        float saturation;

        public State() {}

        public State(String stateName, String stateValue, int hydration, float saturation) {
            this.stateName = stateName;
            this.stateValue = stateValue;
            this.hydration = hydration;
            this.saturation = saturation;
        }
    }
}
