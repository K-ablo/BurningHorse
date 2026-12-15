package net.kablo.items;

import net.kablo.BurningHorse;
import net.kablo.food.ModFoods;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.Compostable;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.function.Function;

public class ModItems {

    public static final Item ONION = registerIem("onion",
            p -> new Item(p.food(ModFoods.ONION, ModFoods.ONION_CONSUMABLE)
                    .compostable(ContextIntProviders.COMPOSTABLE_MEDIUM)));

    public static final Item COOKED_ONION = registerIem("cooked_onion",
            p -> new Item(p.food(ModFoods.COOKED_ONION, ModFoods.COOKED_ONION_CONSUMABLE)));

    public static final Item HALF_ONION = registerIem("half_onion",
            p -> new Item(p.food(ModFoods.HALF_ONION, ModFoods.HALF_ONION_CONSUMABLE)
                    .compostable(ContextIntProviders.COMPOSTABLE_LOW)));

    public static final Item COOKED_HALF_ONION = registerIem("cooked_half_onion",
            p -> new Item(p.food(ModFoods.COOKED_HALF_ONION, ModFoods.COOKED_HALF_ONION_CONSUMABLE)));

    public static final Item FLINT_KNIFE = registerIem("flint_knife",
            p -> new Item(p.sword(ToolMaterial.IRON, 1, 0.8f)
                    .durability(1).equippable(EquipmentSlot.HEAD)));

    public static final Item RAW_HORSE_MEAT = registerIem("raw_horse_meat",
            p -> new Item(p.food(ModFoods.RAW_HORSE_MEAT, ModFoods.RAW_HORSE_MEAT_CONSUMABLE)));

    public static final Item COOKED_HORSE_MEAT = registerIem("cooked_horse_meat",
            p -> new Item(p.food(ModFoods.COOKED_HORSE_MEAT, ModFoods.COOKED_HORSE_MEAT_CONSUMABLE)));

    public static final Item HORSE_SANDWICH = registerIem("horse_sandwich",
            p -> new Item(p.food(ModFoods.HORSE_SANDWICH, ModFoods.HORSE_SANDWICH_CONSUMABLE)));

    public static final Item MCDG2SS = registerIem("mcdg2ss",
            p -> new Item(p.sword(ToolMaterial.NETHERITE,999999999,99999999999999999999f)
                    .durability(999999999)
                    .compostable(ContextIntProviders.COMPOSTABLE_MEDIUM_HIGH)));


    private static Item registerIem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(BurningHorse.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BurningHorse.MOD_ID, name)))));
    }

    public static void registerModItems () {
        BurningHorse.LOGGER.info("Registering Mod Items for " + BurningHorse.MOD_ID);
    }
}
