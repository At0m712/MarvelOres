package atom.marvelores;

import atom.marvelores.block.ModBlocks;
import atom.marvelores.custom.ModMenuTypes;
import atom.marvelores.custom.menu.CrusherScreen;
import atom.marvelores.entity.ModEntities;
import atom.marvelores.entity.client.*;
import atom.marvelores.item.ModItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

@EventBusSubscriber(modid = MarvelOres.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class MarvelOresClient {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.MAPLE_SAPLING.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.POTTED_MAPLE_SAPLING.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.MAPLE_DOOR.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.MAPLE_TRAPDOOR.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.MAPLE_LEAVES.get(), RenderType.cutoutMipped());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.HEARTSHAPED_CROP.get(), RenderType.cutout());

            ItemProperties.register(ModItems.VIBRANIUM_SHIELD.get(), ResourceLocation.withDefaultNamespace("blocking"),
                    (stack, level, entity, seed) -> entity != null && entity.isUsingItem() && entity.getUseItem() == stack ? 1.0F : 0.0F);

            ItemProperties.register(ModItems.HAWKEYE_BOW.get(), ResourceLocation.withDefaultNamespace("pull"),
                    (stack, level, entity, seed) -> {
                        if (entity == null) {
                            return 0.0F;
                        }
                        return entity.getUseItem() != stack ? 0.0F : (float) (stack.getUseDuration(entity) - entity.getUseItemRemainingTicks()) / 20.0F;
                    });

            ItemProperties.register(ModItems.HAWKEYE_BOW.get(), ResourceLocation.withDefaultNamespace("pulling"),
                    (stack, level, entity, seed) -> entity != null && entity.isUsingItem() && entity.getUseItem() == stack ? 1.0F : 0.0F);
        });
    }

    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(ModMenuTypes.CRUSHER_MENU.get(), CrusherScreen::new);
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
        event.register(ModelResourceLocation.standalone(ResourceLocation.fromNamespaceAndPath(MarvelOres.MOD_ID, "item/uru_hammer_3d")));
        event.register(ModelResourceLocation.standalone(ResourceLocation.fromNamespaceAndPath(MarvelOres.MOD_ID, "item/uru_axe_3d")));
        event.register(ModelResourceLocation.standalone(ResourceLocation.fromNamespaceAndPath(MarvelOres.MOD_ID, "item/uru_doublesword_3d")));
        event.register(ModelResourceLocation.standalone(ResourceLocation.fromNamespaceAndPath(MarvelOres.MOD_ID, "item/thanos_gauntlet_3d")));
    }

    @SubscribeEvent
    public static void registerClientExtensions(RegisterClientExtensionsEvent event) {
        IClientItemExtensions ironManExtensions = new IClientItemExtensions() {
            private IronManArmorModel model;

            @Override
            public HumanoidModel<?> getHumanoidArmorModel(LivingEntity livingEntity, ItemStack itemStack, EquipmentSlot equipmentSlot, HumanoidModel<?> original) {
                if (this.model == null) {
                    this.model = new IronManArmorModel(Minecraft.getInstance().getEntityModels().bakeLayer(IronManArmorModel.IRON_MAN_ARMOR));
                }
                this.model.setupVisibility(equipmentSlot);
                return this.model;
            }
        };

        event.registerItem(ironManExtensions,
                ModItems.TITANE_HELMET.get(),
                ModItems.TITANE_CHESTPLATE.get(),
                ModItems.TITANE_LEGGINGS.get(),
                ModItems.TITANE_BOOTS.get());
    }
}
