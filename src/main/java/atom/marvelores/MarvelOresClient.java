package atom.marvelores;

import atom.marvelores.block.ModBlocks;
import atom.marvelores.custom.ModMenuTypes;
import atom.marvelores.custom.menu.CrusherScreen;
import atom.marvelores.entity.ModEntities;
import atom.marvelores.entity.client.*;
import atom.marvelores.item.ModItems;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.ModelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = MarvelOres.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class MarvelOresClient {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            MenuScreens.register(ModMenuTypes.CRUSHER_MENU.get(), CrusherScreen::new);

            ItemBlockRenderTypes.setRenderLayer(ModBlocks.MAPLE_SAPLING.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.POTTED_MAPLE_SAPLING.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.MAPLE_DOOR.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.MAPLE_TRAPDOOR.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.MAPLE_LEAVES.get(), RenderType.cutoutMipped());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.HEARTSHAPED_CROP.get(), RenderType.cutout());

            ItemProperties.register(ModItems.VIBRANIUM_SHIELD.get(), new ResourceLocation("blocking"),
                    (stack, level, entity, seed) -> entity != null && entity.isUsingItem() && entity.getUseItem() == stack ? 1.0F : 0.0F);

            ItemProperties.register(ModItems.HAWKEYE_BOW.get(), new ResourceLocation("pull"),
                    (stack, level, entity, seed) -> {
                        if (entity == null) {
                            return 0.0F;
                        }
                        return entity.getUseItem() != stack ? 0.0F : (float) (stack.getUseDuration() - entity.getUseItemRemainingTicks()) / 20.0F;
                    });

            ItemProperties.register(ModItems.HAWKEYE_BOW.get(), new ResourceLocation("pulling"),
                    (stack, level, entity, seed) -> entity != null && entity.isUsingItem() && entity.getUseItem() == stack ? 1.0F : 0.0F);
        });
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.MJOLNIR.get(), MjolnirProjectileRenderer::new);
        event.registerEntityRenderer(ModEntities.STORMBREAKER.get(), StormBreakerProjectileRenderer::new);
        event.registerEntityRenderer(ModEntities.THANOS.get(), ThanosRenderer::new);
    }

    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(MjolnirProjectileModel.MJOLNIR, MjolnirProjectileModel::getTexturedModelData);
        event.registerLayerDefinition(StormBreakerProjectileModel.STORMBREAKER, StormBreakerProjectileModel::getTexturedModelData);
        event.registerLayerDefinition(IronManArmorModel.IRON_MAN_ARMOR, IronManArmorModel::getTexturedModelData);
        event.registerLayerDefinition(ModModelLayerLocations.THANOS, ThanosModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerAdditionalModels(ModelEvent.RegisterAdditional event) {
        event.register(new ResourceLocation(MarvelOres.MOD_ID, "item/uru_hammer_3d"));
        event.register(new ResourceLocation(MarvelOres.MOD_ID, "item/uru_axe_3d"));
        event.register(new ResourceLocation(MarvelOres.MOD_ID, "item/uru_doublesword_3d"));
        event.register(new ResourceLocation(MarvelOres.MOD_ID, "item/thanos_gauntlet_3d"));
    }
}
