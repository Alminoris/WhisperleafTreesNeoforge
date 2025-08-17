package net.alminoris.whisperleaftrees.block.entity;

import net.alminoris.whisperleaftrees.WhisperleafTrees;
import net.alminoris.whisperleaftrees.util.helper.ModBlockSetsHelper;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class ModBlockEntities
{
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, WhisperleafTrees.MOD_ID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ModSignBlockEntity>> MOD_SIGN =
            BLOCK_ENTITIES.register("mod_sign", () ->
                    BlockEntityType.Builder.of(ModSignBlockEntity::new,
                            ModBlockSetsHelper.WOODEN_SIGNS.get("willow").get(), ModBlockSetsHelper.WOODEN_WALL_SIGNS.get("willow").get(),
                            ModBlockSetsHelper.WOODEN_SIGNS.get("poplar").get(), ModBlockSetsHelper.WOODEN_WALL_SIGNS.get("poplar").get(),
                            ModBlockSetsHelper.WOODEN_SIGNS.get("alder").get(), ModBlockSetsHelper.WOODEN_WALL_SIGNS.get("alder").get(),
                            ModBlockSetsHelper.WOODEN_SIGNS.get("aspen").get(), ModBlockSetsHelper.WOODEN_WALL_SIGNS.get("aspen").get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ModHangingSignBlockEntity>> MOD_HANGING_SIGN =
            BLOCK_ENTITIES.register("mod_hanging_sign", () ->
                    BlockEntityType.Builder.of(ModHangingSignBlockEntity::new,
                            ModBlockSetsHelper.WOODEN_HANGING_SIGNS.get("willow").get(), ModBlockSetsHelper.WOODEN_WALL_HANGING_SIGNS.get("willow").get(),
                            ModBlockSetsHelper.WOODEN_HANGING_SIGNS.get("poplar").get(), ModBlockSetsHelper.WOODEN_WALL_HANGING_SIGNS.get("poplar").get(),
                            ModBlockSetsHelper.WOODEN_HANGING_SIGNS.get("alder").get(), ModBlockSetsHelper.WOODEN_WALL_HANGING_SIGNS.get("alder").get(),
                            ModBlockSetsHelper.WOODEN_HANGING_SIGNS.get("aspen").get(), ModBlockSetsHelper.WOODEN_WALL_HANGING_SIGNS.get("aspen").get()).build(null));


    public static void register(IEventBus eventBus)
    {
        BLOCK_ENTITIES.register(eventBus);
    }
}