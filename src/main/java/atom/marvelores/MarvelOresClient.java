package atom.marvelores;

import atom.marvelores.block.ModBlocks;
import atom.marvelores.entity.ModEntities;
import atom.marvelores.entity.client.*;
import atom.marvelores.item.ModItems;
import atom.marvelores.screen.ModScreenHandlers;
import atom.marvelores.screen.custom.CrusherScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ArmorRenderer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.gui.screen.ingame.HandledScreens;
import net.minecraft.client.render.BlockRenderLayer;
import net.minecraft.util.Identifier;

public class MarvelOresClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {

        HandledScreens.register(ModScreenHandlers.GROWTH_CHAMBER_SCREEN_HANDLER, CrusherScreen::new);

        BlockRenderLayerMap.putBlock(ModBlocks.MAPLE_SAPLING, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.MAPLE_DOOR, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.MAPLE_TRAPDOOR, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.HEARTSHAPED_CROP, BlockRenderLayer.CUTOUT);

        EntityRendererRegistry.register(ModEntities.MJOLNIR, MjolnirProjectileRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(MjolnirProjectileModel.MJOLNIR, MjolnirProjectileModel::getTexturedModelData);

        EntityRendererRegistry.register(ModEntities.STORMBREAKER, StormBreakerProjectileRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(StormBreakerProjectileModel.STORMBREAKER, StormBreakerProjectileModel::getTexturedModelData);

        EntityModelLayerRegistry.registerModelLayer(IronManArmorModel.IRON_MAN_ARMOR, IronManArmorModel::getTexturedModelData);

        EntityModelLayerRegistry.registerModelLayer(ModModelLayerLocations.THANOS, ThanosModel::createBodyLayer);
        EntityRendererRegistry.register(ModEntities.THANOS, ThanosRenderer::new);

        WorldRenderEvents.AFTER_ENTITIES.register(GauntletBeamRenderer::render);

        HudElementRegistry.attachElementAfter(
                VanillaHudElements.MISC_OVERLAYS,
                Identifier.of(MarvelOres.MOD_ID, "time_stop_overlay"),
                TimeStopClientEffect::render
        );

        ArmorRenderer.register(
                context -> new IronManArmorRenderer(new IronManArmorModel(context.getPart(IronManArmorModel.IRON_MAN_ARMOR))),
                ModItems.TITANE_HELMET,
                ModItems.TITANE_CHESTPLATE,
                ModItems.TITANE_LEGGINGS,
                ModItems.TITANE_BOOTS
        );
    }
}
