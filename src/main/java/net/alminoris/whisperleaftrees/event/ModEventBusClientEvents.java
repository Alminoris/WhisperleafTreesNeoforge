package net.alminoris.whisperleaftrees.event;

import net.alminoris.whisperleaftrees.WhisperleafTrees;
import net.alminoris.whisperleaftrees.block.entity.ModBlockEntities;
import net.alminoris.whisperleaftrees.entity.client.ModModelLayers;
import net.minecraft.client.model.BoatModel;
import net.minecraft.client.model.ChestBoatModel;
import net.minecraft.client.renderer.blockentity.HangingSignRenderer;
import net.minecraft.client.renderer.blockentity.SignRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

import static net.alminoris.whisperleaftrees.util.helper.ModBlockSetsHelper.WOOD_NAMES;

@EventBusSubscriber(modid = WhisperleafTrees.MOD_ID, value = Dist.CLIENT)
public class ModEventBusClientEvents
{
    @SubscribeEvent
    public static void registerLayer(EntityRenderersEvent.RegisterLayerDefinitions event)
    {
        for(String name : WOOD_NAMES)
        {
            event.registerLayerDefinition(ModModelLayers.BOAT_LAYERS.get(name), BoatModel::createBodyModel);
            event.registerLayerDefinition(ModModelLayers.CHEST_BOAT_LAYERS.get(name), ChestBoatModel::createBodyModel);
        }
    }

    @SubscribeEvent
    public static void registerBER(EntityRenderersEvent.RegisterRenderers event)
    {
        event.registerBlockEntityRenderer(ModBlockEntities.MOD_SIGN.get(), SignRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.MOD_HANGING_SIGN.get(), HangingSignRenderer::new);
    }
}