package net.alminoris.whisperleaftrees;

import net.alminoris.whisperleaftrees.block.ModBlocks;
import net.alminoris.whisperleaftrees.entity.ModEntities;
import net.alminoris.whisperleaftrees.entity.client.ModBoatRenderer;
import net.alminoris.whisperleaftrees.util.helper.ModBlockSetsHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

import static net.alminoris.whisperleaftrees.util.helper.ModBlockSetsHelper.WOOD_NAMES;

@Mod(value = WhisperleafTrees.MOD_ID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = WhisperleafTrees.MOD_ID, value = Dist.CLIENT)
public class WhisperleafTreesClient {
    public WhisperleafTreesClient(ModContainer container)
    {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event)
    {
        for(String name : WOOD_NAMES)
            Sheets.addWoodType(ModBlockSetsHelper.WOOD_TYPES.get(name));

        EntityRenderers.register(ModEntities.MOD_BOAT.get(), pContext -> new ModBoatRenderer(pContext, false));
        EntityRenderers.register(ModEntities.MOD_CHEST_BOAT.get(), pContext -> new ModBoatRenderer(pContext, true));

        event.enqueueWork(() ->
        {
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.WILLOW_VINES.get(), RenderType.cutout());

            for (String name : WOOD_NAMES)
            {
                ItemBlockRenderTypes.setRenderLayer(ModBlockSetsHelper.WOODEN_DOORS.get(name).get(), RenderType.cutout());

                ItemBlockRenderTypes.setRenderLayer(ModBlockSetsHelper.WOODEN_TRAPDOORS.get(name).get(), RenderType.cutout());

                ItemBlockRenderTypes.setRenderLayer(ModBlockSetsHelper.WOODEN_SAPLINGS.get(name).get(), RenderType.cutout());
            }
        });
    }
}
