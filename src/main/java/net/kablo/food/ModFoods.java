package net.kablo.food;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

public class ModFoods {
    public static final FoodProperties ONION = new FoodProperties.Builder().nutrition(2).saturationModifier(0.5f).alwaysEdible().build();

    public static final Consumable ONION_CONSUMABLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect
                    (new MobEffectInstance(MobEffects.HUNGER, 120), 0.75f))
            .onConsume(new ApplyStatusEffectsConsumeEffect
                    (new MobEffectInstance(MobEffects.POISON, 90, 2)))
            .build();

    public static final FoodProperties COOKED_ONION = new FoodProperties.Builder().nutrition(8).saturationModifier(0.5f).alwaysEdible().build();

    public static final Consumable COOKED_ONION_CONSUMABLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect
                    (new MobEffectInstance(MobEffects.ABSORPTION, 120), 0.45f))
            .onConsume(new ApplyStatusEffectsConsumeEffect
                    (new MobEffectInstance(MobEffects.SPEED, 120), 0.45f))
            .onConsume(new ApplyStatusEffectsConsumeEffect
                    (new MobEffectInstance(MobEffects.REGENERATION, 120, 2), 0.45f))
            .onConsume(new ApplyStatusEffectsConsumeEffect
                    (new MobEffectInstance(MobEffects.RESISTANCE, 120), 0.45f))
            .build();


    public static final FoodProperties HALF_ONION = new FoodProperties.Builder().nutrition(3).saturationModifier(0.5f).alwaysEdible().build();

    public static final Consumable HALF_ONION_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(1.125f)
            .onConsume(new ApplyStatusEffectsConsumeEffect
                    (new MobEffectInstance(MobEffects.HUNGER, 60), 0.375f))
            .onConsume(new ApplyStatusEffectsConsumeEffect
                    (new MobEffectInstance(MobEffects.POISON, 45, 2)))
            .build();

    public static final FoodProperties COOKED_HALF_ONION = new FoodProperties.Builder().nutrition(4).saturationModifier(0.5f).alwaysEdible().build();

    public static final Consumable COOKED_HALF_ONION_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(1.125f)
            .onConsume(new ApplyStatusEffectsConsumeEffect
                    (new MobEffectInstance(MobEffects.ABSORPTION, 120), 0.45f))
            .onConsume(new ApplyStatusEffectsConsumeEffect
                    (new MobEffectInstance(MobEffects.SPEED, 120), 0.45f))
            .onConsume(new ApplyStatusEffectsConsumeEffect
                    (new MobEffectInstance(MobEffects.REGENERATION, 120, 2), 0.35f))
            .onConsume(new ApplyStatusEffectsConsumeEffect
                    (new MobEffectInstance(MobEffects.RESISTANCE, 120), 0.35f))
            .build();


    public static final FoodProperties RAW_HORSE_MEAT = new FoodProperties.Builder().nutrition(4).saturationModifier(0.5f).build();

    public static final Consumable RAW_HORSE_MEAT_CONSUMABLE = Consumables.defaultFood().build();


    public static final FoodProperties COOKED_HORSE_MEAT = new FoodProperties.Builder().nutrition(10).saturationModifier(0.75f).build();

    public static final Consumable COOKED_HORSE_MEAT_CONSUMABLE = Consumables.defaultFood().build();


    public static final FoodProperties HORSE_SANDWICH = new FoodProperties.Builder().nutrition(15).saturationModifier(0.4f).alwaysEdible().build();

    public static final Consumable HORSE_SANDWICH_CONSUMABLE = Consumables.defaultFood().build();

}
