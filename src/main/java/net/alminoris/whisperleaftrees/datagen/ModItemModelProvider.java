package net.alminoris.whisperleaftrees.datagen;

import net.alminoris.whisperleaftrees.WhisperleafTrees;
import net.alminoris.whisperleaftrees.util.helper.ModBlockSetsHelper;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;

public class ModItemModelProvider extends ItemModelProvider
{
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper)
    {
        super(output, WhisperleafTrees.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels()
    {
        for (String name : ModBlockSetsHelper.WOOD_NAMES)
        {
            buttonItem(ModBlockSetsHelper.WOODEN_BUTTONS.get(name), ModBlockSetsHelper.WOODEN_PLANKS.get(name));
            fenceItem(ModBlockSetsHelper.WOODEN_FENCES.get(name), ModBlockSetsHelper.WOODEN_PLANKS.get(name));

            simpleBlockItem(ModBlockSetsHelper.WOODEN_DOORS.get(name));

            saplingItem(ModBlockSetsHelper.WOODEN_SAPLINGS.get(name));

            simpleItem(ModBlockSetsHelper.WOODEN_SIGN_ITEMS.get(name));
            simpleItem(ModBlockSetsHelper.WOODEN_HANGING_SIGN_ITEMS.get(name));

            simpleItem(ModBlockSetsHelper.WOODEN_BOATS.get(name));
            simpleItem(ModBlockSetsHelper.WOODEN_CHEST_BOATS.get(name));
        }
    }

    private ItemModelBuilder saplingItem(DeferredBlock<Block> item)
    {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.parse("item/generated")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(WhisperleafTrees.MOD_ID,"block/" + item.getId().getPath()));
    }

    public void buttonItem(DeferredBlock<?> block, DeferredBlock<Block> baseBlock) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/button_inventory"))
                .texture("texture",  ResourceLocation.fromNamespaceAndPath(WhisperleafTrees.MOD_ID,
                        "block/" + baseBlock.getId().getPath()));
    }

    public void fenceItem(DeferredBlock<?> block, DeferredBlock<Block> baseBlock) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/fence_inventory"))
                .texture("texture",  ResourceLocation.fromNamespaceAndPath(WhisperleafTrees.MOD_ID,
                        "block/" + baseBlock.getId().getPath()));
    }

    private ItemModelBuilder simpleItem(DeferredItem<Item> item)
    {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.parse("item/generated")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(WhisperleafTrees.MOD_ID,"item/" + item.getId().getPath()));
    }

    private ItemModelBuilder simpleBlockItem(DeferredBlock<? extends Block> item)
    {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.parse("item/generated")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(WhisperleafTrees.MOD_ID,"item/" + item.getId().getPath()));
    }
}