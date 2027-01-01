package atom.marvelores;

import atom.marvelores.block.ModBlocks;
import atom.marvelores.custom.ModMenuTypes;
import atom.marvelores.custom.menu.CrusherScreen;
import atom.marvelores.entity.ModEntities;
import atom.marvelores.entity.client.*;
import atom.marvelores.item.ModItems;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.fabricmc.fabric.api.client.rendering.v1.ArmorRenderer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;

public class MarvelOresClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        MenuScreens.register(ModMenuTypes.CRUSHER_MENU, CrusherScreen::new);

        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.MAPLE_SAPLING, RenderType.cutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.POTTED_MAPLE_SAPLING, RenderType.cutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.MAPLE_DOOR, RenderType.cutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.MAPLE_TRAPDOOR, RenderType.cutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.MAPLE_LEAVES, RenderType.cutoutMipped());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.HEARTSHAPED_CROP, RenderType.cutout());

        EntityRendererRegistry.register(ModEntities.MJOLNIR, MjolnirProjectileRenderer::new);
        EntityRendererRegistry.register(ModEntities.STORMBREAKER, StormBreakerProjectileRenderer::new);
        EntityRendererRegistry.register(ModEntities.THANOS, ThanosRenderer::new);

        EntityModelLayerRegistry.registerModelLayer(MjolnirProjectileModel.MJOLNIR, MjolnirProjectileModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(StormBreakerProjectileModel.STORMBREAKER, StormBreakerProjectileModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(IronManArmorModel.IRON_MAN_ARMOR, IronManArmorModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayerLocations.THANOS, ThanosModel::createBodyLayer);

        WorldRenderEvents.AFTER_ENTITIES.register(GauntletBeamRenderer::render);
        HudRenderCallback.EVENT.register(TimeStopClientEffect::render);

        ArmorRenderer.register(
                new IronManArmorRenderer(),
                ModItems.TITANE_HELMET,
                ModItems.TITANE_CHESTPLATE,
                ModItems.TITANE_LEGGINGS,
                ModItems.TITANE_BOOTS
        );

        ModelLoadingPlugin.register(pluginContext -> {
            pluginContext.addModels(
                    ResourceLocation.fromNamespaceAndPath(MarvelOres.MOD_ID, "item/uru_hammer_3d"),
                    ResourceLocation.fromNamespaceAndPath(MarvelOres.MOD_ID, "item/uru_axe_3d"),
                    ResourceLocation.fromNamespaceAndPath(MarvelOres.MOD_ID, "item/uru_doublesword_3d"),
                    ResourceLocation.fromNamespaceAndPath(MarvelOres.MOD_ID, "item/thanos_gauntlet_3d")
            );
        });

        ItemProperties.register(ModItems.VIBRANIUM_SHIELD, ResourceLocation.withDefaultNamespace("blocking"),
                (stack, level, entity, seed) -> entity != null && entity.isUsingItem() && entity.getUseItem() == stack ? 1.0F : 0.0F);

        ItemProperties.register(ModItems.HAWKEYE_BOW, ResourceLocation.withDefaultNamespace("pull"),
                (stack, level, entity, seed) -> {
                    if (entity == null) {
                        return 0.0F;
                    }
                    return entity.getUseItem() != stack ? 0.0F : (float) (stack.getUseDuration(entity) - entity.getUseItemRemainingTicks()) / 20.0F;
                });

        ItemProperties.register(ModItems.HAWKEYE_BOW, ResourceLocation.withDefaultNamespace("pulling"),
                (stack, level, entity, seed) -> entity != null && entity.isUsingItem() && entity.getUseItem() == stack ? 1.0F : 0.0F);
    }
}
