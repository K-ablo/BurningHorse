package net.kablo.creativemodetab;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.kablo.BurningHorse;
import net.kablo.items.ModItems;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModCreativeModeTabs {
    public static final CreativeModeTab TEARS_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(BurningHorse.MOD_ID, "burning_horse_items"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModItems.FLINT_KNIFE))
                    .title(Component.translatable("cvtab.burning_horse.burning_horse_tab"))
                    .displayItems((parameters, output) -> {

                        output.accept(ModItems.FLINT_KNIFE);
                        output.accept(ModItems.RAW_HORSE_MEAT);
                        output.accept(ModItems.COOKED_HORSE_MEAT);
                        output.accept(ModItems.HORSE_SANDWICH);
                        output.accept(ModItems.ONION);
                        output.accept(ModItems.COOKED_ONION);
                        output.accept(ModItems.HALF_ONION);
                        output.accept(ModItems.COOKED_HALF_ONION);
                        output.accept(ModItems.MCDG2SS);

                    }).build());

    public static void registerModCreativeModeTabs() {
        BurningHorse.LOGGER.info("Registering Creative Mode Tabs for " + BurningHorse.MOD_ID);
    }
}
