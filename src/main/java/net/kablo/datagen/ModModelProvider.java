package net.kablo.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.kablo.items.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.createFlatItemModel(ModItems.ONION, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.COOKED_ONION, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.HALF_ONION, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.COOKED_HALF_ONION, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.FLINT_KNIFE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.RAW_HORSE_MEAT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.COOKED_HORSE_MEAT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.HORSE_SANDWICH, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ModItems.MCDG2SS, ModelTemplates.FLAT_ITEM);
    }
}