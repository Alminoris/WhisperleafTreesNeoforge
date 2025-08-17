package net.alminoris.whisperleaftrees.block;

import net.alminoris.whisperleaftrees.WhisperleafTrees;
import net.alminoris.whisperleaftrees.block.custom.ModHangingSignBlock;
import net.alminoris.whisperleaftrees.block.custom.ModStandingSignBlock;
import net.alminoris.whisperleaftrees.block.custom.ModWallHangingSignBlock;
import net.alminoris.whisperleaftrees.block.custom.ModWallSignBlock;
import net.alminoris.whisperleaftrees.item.ModItems;
import net.alminoris.whisperleaftrees.util.helper.ModBlockSetsHelper;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlocks
{
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(WhisperleafTrees.MOD_ID);

    public static final DeferredBlock<Block> WILLOW_VINES = registerBlock("willow_vines",
            () -> new VineBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.VINE)));

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block)
    {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block)
    {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus)
    {
        BLOCKS.register(eventBus);
    }

    public static DeferredBlock<Block> registerLeavesBlock(String name)
    {
        return registerBlock(name+"_leaves",
                () -> new LeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    }

    public static DeferredBlock<Block> registerLogsBlock(String name)
    {
        return registerBlock(name+"_log",
                () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)));
    }

    public static DeferredBlock<Block> registerWoodsBlock(String name)
    {
        return registerBlock(name+"_wood",
                () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD)));
    }

    public static DeferredBlock<Block> registerStrippedLogsBlock(String name)
    {
        return registerBlock("stripped_"+name+"_log",
                () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG)));
    }

    public static DeferredBlock<Block> registerStrippedWoodsBlock(String name)
    {
        return registerBlock("stripped_"+name+"_wood",
                () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_WOOD)));
    }

    public static DeferredBlock<Block> registerPlanksBlock(String name)
    {
        return registerBlock(name+"_planks",
                () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    }

    public static DeferredBlock<Block> registerSlabBlock(String name)
    {
        return registerBlock(name+"_slab",
                () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB)));
    }

    public static DeferredBlock<Block> registerStairsBlock(String name, DeferredBlock<Block> planks)
    {
        return registerBlock(name+"_stairs",
                () -> new StairBlock(planks.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS)));
    }

    public static DeferredBlock<Block> registerFenceBlock(String name)
    {
        return registerBlock(name+"_fence",
                () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE)));
    }

    public static DeferredBlock<Block> registerFenceGateBlock(String name)
    {
        return registerBlock(name+"_fence_gate",
                () -> new FenceGateBlock(ModBlockSetsHelper.WOOD_TYPES.get(name), BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE)));
    }

    public static DeferredBlock<Block> registerDoorBlock(String name)
    {
        return registerBlock(name+"_door",
                () -> new DoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR)));
    }

    public static DeferredBlock<Block> registerTrapdoorBlock(String name)
    {
        return registerBlock(name+"_trapdoor",
                () -> new TrapDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR)));
    }

    public static DeferredBlock<Block> registerButtonBlock(String name)
    {
        return registerBlock(name+"_button",
                () -> new ButtonBlock(BlockSetType.OAK, 30, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON)));
    }

    public static DeferredBlock<Block> registerPressurePlateBlock(String name)
    {
        return registerBlock(name+"_pressure_plate",
                () -> new PressurePlateBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PRESSURE_PLATE)));
    }

    public static DeferredBlock<Block> registerSaplingBlock(String name, TreeGrower saplingGenerator)
    {
        return registerBlock(name+"_sapling",
                () -> new SaplingBlock(saplingGenerator, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING)));
    }

    public static DeferredBlock<Block> registerSignBlock(String name)
    {
        return registerBlock(name + "_sign",
                () -> new ModStandingSignBlock(ModBlockSetsHelper.WOOD_TYPES.get(name), BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN)));
    }

    public static DeferredBlock<Block> registerWallSignBlock(String name)
    {
        return registerBlock(name+"_wall_sign",
                () -> new ModWallSignBlock(ModBlockSetsHelper.WOOD_TYPES.get(name), BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN)));
    }

    public static DeferredBlock<Block> registerHangingSignBlock(String name)
    {
        return registerBlock(name+"_hanging_sign",
                () -> new ModHangingSignBlock(ModBlockSetsHelper.WOOD_TYPES.get(name), BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN)));
    }

    public static DeferredBlock<Block> registerWallHangingSignBlock(String name)
    {
        return registerBlock(name+"_wall_hanging_sign",
                () -> new ModWallHangingSignBlock(ModBlockSetsHelper.WOOD_TYPES.get(name), BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN)));
    }
}