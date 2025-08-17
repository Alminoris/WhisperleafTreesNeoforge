package net.alminoris.whisperleaftrees.datagen;

import net.alminoris.whisperleaftrees.WhisperleafTrees;
import net.alminoris.whisperleaftrees.util.helper.ModBlockSetsHelper;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.*;

import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

public class ModBlockStateProvider extends BlockStateProvider
{
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper)
    {
        super(output, WhisperleafTrees.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels()
    {
        for (String name : ModBlockSetsHelper.WOOD_NAMES)
        {
            blockWithItem(ModBlockSetsHelper.WOODEN_PLANKS.get(name));

            stairsBlock((StairBlock) ModBlockSetsHelper.WOODEN_STAIRS.get(name).get(), blockTexture(ModBlockSetsHelper.WOODEN_PLANKS.get(name).get()));
            slabBlock((SlabBlock) ModBlockSetsHelper.WOODEN_SLABS.get(name).get(), blockTexture(ModBlockSetsHelper.WOODEN_PLANKS.get(name).get()), blockTexture(ModBlockSetsHelper.WOODEN_PLANKS.get(name).get()));

            buttonBlock((ButtonBlock) ModBlockSetsHelper.WOODEN_BUTTONS.get(name).get(), blockTexture(ModBlockSetsHelper.WOODEN_PLANKS.get(name).get()));
            pressurePlateBlock((PressurePlateBlock) ModBlockSetsHelper.WOODEN_PRESSURE_PLATES.get(name).get(), blockTexture(ModBlockSetsHelper.WOODEN_PLANKS.get(name).get()));

            fenceBlock((FenceBlock) ModBlockSetsHelper.WOODEN_FENCES.get(name).get(), blockTexture(ModBlockSetsHelper.WOODEN_PLANKS.get(name).get()));
            fenceGateBlock((FenceGateBlock) ModBlockSetsHelper.WOODEN_FENCE_GATES.get(name).get(), blockTexture(ModBlockSetsHelper.WOODEN_PLANKS.get(name).get()));

            doorBlockWithRenderType((DoorBlock) ModBlockSetsHelper.WOODEN_DOORS.get(name).get(), modLoc("block/"+name+"_door_bottom"), modLoc("block/"+name+"_door_top"), "cutout");
            trapdoorBlockWithRenderType((TrapDoorBlock) ModBlockSetsHelper.WOODEN_TRAPDOORS.get(name).get(), modLoc("block/"+name+"_trapdoor"), true, "cutout");

            blockItem(ModBlockSetsHelper.WOODEN_STAIRS.get(name));
            blockItem(ModBlockSetsHelper.WOODEN_SLABS.get(name));
            blockItem(ModBlockSetsHelper.WOODEN_PRESSURE_PLATES.get(name));
            blockItem(ModBlockSetsHelper.WOODEN_FENCE_GATES.get(name));
            blockItem(ModBlockSetsHelper.WOODEN_TRAPDOORS.get(name), "_bottom");

            logBlock((RotatedPillarBlock) ModBlockSetsHelper.LOGS.get(name).get());
            axisBlock((RotatedPillarBlock) ModBlockSetsHelper.WOODS.get(name).get(), blockTexture(ModBlockSetsHelper.LOGS.get(name).get()), blockTexture(ModBlockSetsHelper.LOGS.get(name).get()));
            logBlock((RotatedPillarBlock) ModBlockSetsHelper.STRIPPED_LOGS.get(name).get());
            axisBlock((RotatedPillarBlock) ModBlockSetsHelper.STRIPPED_WOODS.get(name).get(), blockTexture(ModBlockSetsHelper.STRIPPED_LOGS.get(name).get()), blockTexture(ModBlockSetsHelper.STRIPPED_LOGS.get(name).get()));

            blockItem(ModBlockSetsHelper.LOGS.get(name));
            blockItem(ModBlockSetsHelper.WOODS.get(name));
            blockItem(ModBlockSetsHelper.STRIPPED_LOGS.get(name));
            blockItem(ModBlockSetsHelper.STRIPPED_WOODS.get(name));

            leavesBlock(ModBlockSetsHelper.LEAVES.get(name));
            saplingBlock(ModBlockSetsHelper.WOODEN_SAPLINGS.get(name));

            signBlock(((StandingSignBlock) ModBlockSetsHelper.WOODEN_SIGNS.get(name).get()), ((WallSignBlock) ModBlockSetsHelper.WOODEN_WALL_SIGNS.get(name).get()),
                    blockTexture(ModBlockSetsHelper.WOODEN_PLANKS.get(name).get()));

            hangingSignBlock(ModBlockSetsHelper.WOODEN_HANGING_SIGNS.get(name).get(), ModBlockSetsHelper.WOODEN_WALL_HANGING_SIGNS.get(name).get(),
                    blockTexture(ModBlockSetsHelper.WOODEN_PLANKS.get(name).get()));
        }
    }

    public void hangingSignBlock(Block signBlock, Block wallSignBlock, ResourceLocation texture)
    {
        ModelFile sign = models().sign(signBlock.getDescriptionId(), texture);
        hangingSignBlock(signBlock, wallSignBlock, sign);
    }

    public void hangingSignBlock(Block signBlock, Block wallSignBlock, ModelFile sign)
    {
        simpleBlock(signBlock, sign);
        simpleBlock(wallSignBlock, sign);
    }

    private void saplingBlock(DeferredBlock<Block> blockDeferredBlock)
    {
        simpleBlock(blockDeferredBlock.get(),
                models().cross(blockDeferredBlock.getId().getPath(), blockTexture(blockDeferredBlock.get())).renderType("cutout"));
    }

    private void leavesBlock(DeferredBlock<Block> blockDeferredBlock)
    {
        simpleBlockWithItem(blockDeferredBlock.get(),
                models().singleTexture(blockDeferredBlock.getId().getPath(), ResourceLocation.parse("minecraft:block/leaves"),
                        "all", blockTexture(blockDeferredBlock.get())).renderType("cutout"));
    }

    private void blockWithItem(DeferredBlock<Block> blockDeferredBlock)
    {
        simpleBlockWithItem(blockDeferredBlock.get(), cubeAll(blockDeferredBlock.get()));
    }

    private void blockItem(DeferredBlock<? extends Block> blockDeferredBlock)
    {
        simpleBlockItem(blockDeferredBlock.get(), new ModelFile.UncheckedModelFile("whisperleaftrees:block/" +
                blockDeferredBlock.getId().getPath()));
    }

    private void blockItem(DeferredBlock<? extends Block> blockDeferredBlock, String appendix)
    {
        simpleBlockItem(blockDeferredBlock.get(), new ModelFile.UncheckedModelFile("whisperleaftrees:block/" +
                blockDeferredBlock.getId().getPath() + appendix));
    }
}