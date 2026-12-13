package net.kablo;

import net.fabricmc.api.ModInitializer;

import net.kablo.creativemodetab.ModCreativeModeTabs;
import net.kablo.items.ModItems;
import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BurningHorse implements ModInitializer {
	public static final String MOD_ID = "burning_horse";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModCreativeModeTabs.registerModCreativeModeTabs();
		ModItems.registerModItems();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
