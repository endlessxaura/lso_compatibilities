package com.endlessxaura.lso_compatibilities.config.categories;

import java.util.LinkedList;
import java.util.List;

import com.endlessxaura.lso_compatibilities.config.utils.IThirstCategory;

import net.minecraft.world.effect.MobEffect;
import sfiomn.legendarysurvivaloverhaul.api.data.builder.IThirstData;
import sfiomn.legendarysurvivaloverhaul.api.data.providers.ThirstDataProvider;

public class ConsumableThirst implements IThirstCategory, Cloneable {
    public int hydration;
    public float saturation;
    public String propertyName;
    public String propertyValue;
    public List<OnConsume> effects = new LinkedList<OnConsume>();

    public ConsumableThirst(int hydration, float saturation) {
        this.hydration = hydration;
        this.saturation = saturation;
    }

    /*
        Adds a property dependency to this consumable value.
        Note: this does not return a new instance. It updates the object in place.
        @return this instance
    */
    public ConsumableThirst dependsOn(String propertyName, String propertyValue) {
        this.propertyName = propertyName;
        this.propertyValue = propertyValue;
        return this;
    }

    /*
        Adds an effect that occurs on consumption.
        Note: this does not return a new instance. It updates the object in place.
        @return this instance
    */
    public ConsumableThirst withEffect(OnConsume effect) {
        this.effects.add(effect);
        return this;
    }

    public void apply(ThirstDataProvider provider, String ... appliesTo) {
        for (String appliedTo : appliesTo) {
            if (hydration != 0 || saturation != 0) {
                
                IThirstData data = provider.thirstData(hydration, saturation);
                if (propertyName != null && propertyValue != null) {
                    data.addProperty(propertyName, propertyValue);
                }
                for (OnConsume effect : effects) {
                    data.addEffect(effect.effect, effect.duration, effect.chance);
                }
                provider.consumable(appliedTo).addThirst(data);
            }
        }
    }

    /*
        An effect that happens on consumption
    */
    public static class OnConsume {
        public MobEffect effect;
        public int duration;
        public float chance = 1f;

        public OnConsume(MobEffect effect, int duration) {
            this.effect = effect;
            this.duration = duration;
        }

        public OnConsume(MobEffect effect, int duration, float chance) {
            this.effect = effect;
            this.duration = duration;
            this.chance = chance;
        }
    }
}
