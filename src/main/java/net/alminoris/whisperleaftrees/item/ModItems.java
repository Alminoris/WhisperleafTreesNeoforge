package net.alminoris.whisperleaftrees.item;

import net.alminoris.whisperleaftrees.WhisperleafTrees;
import net.alminoris.whisperleaftrees.entity.custom.ModBoatEntity;
import net.alminoris.whisperleaftrees.item.custom.ModBoatItem;
import net.minecraft.world.item.HangingSignItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SignItem;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

import static net.alminoris.whisperleaftrees.util.helper.ModBlockSetsHelper.*;

public class ModItems
{
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(WhisperleafTrees.MOD_ID);

    static
    {
        for (String name : WOOD_NAMES)
        {
            WOODEN_SIGN_ITEMS.put(name, registerSignItem(name, WOODEN_SIGNS.get(name), WOODEN_WALL_SIGNS.get(name)));
            WOODEN_HANGING_SIGN_ITEMS.put(name, registerHangingSignItem(name, WOODEN_HANGING_SIGNS.get(name), WOODEN_WALL_HANGING_SIGNS.get(name)));

            WOODEN_BOATS.put(name, registerBoatItem(name));
            WOODEN_CHEST_BOATS.put(name, registerChestBoatItem(name));
        }
    }

    private static <T extends Item> DeferredItem<T> registerItem(String name, Supplier<T> item)
    {
        return ITEMS.register(name, item);
    }

    public static void register(IEventBus eventBus)
    {
        ITEMS.register(eventBus);
    }

    public static DeferredItem<Item> registerBoatItem(String name)
    {
        return registerItem(name+"_boat",
                () -> new ModBoatItem(false, ModBoatEntity.Type.byName(name), new Item.Properties()));
    }

    public static DeferredItem<Item> registerChestBoatItem(String name)
    {
        return registerItem(name+"_chest_boat",
                () -> new ModBoatItem(true, ModBoatEntity.Type.byName(name), new Item.Properties()));
    }

    public static DeferredItem<Item> registerSignItem(String name, Supplier<Block> signBlock, Supplier<Block> wallSignBlock)
    {
        return registerItem(name+"_sign_item", ()-> new SignItem(new Item.Properties().stacksTo(16), signBlock.get(), wallSignBlock.get()));
    }

    public static DeferredItem<Item> registerHangingSignItem(String name, Supplier<Block> hangingSignBlock, Supplier<Block> wallHangingSignBlock)
    {
        return registerItem(name+"_hanging_sign_item", ()-> new HangingSignItem(hangingSignBlock.get(), wallHangingSignBlock.get(), new Item.Properties().stacksTo(16)));
    }
}