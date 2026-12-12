package atom.marvelores;

import atom.marvelores.custom.ModMenuTypes;
import atom.marvelores.custom.menu.CrusherScreen;
import atom.marvelores.entity.ModEntities;
import atom.marvelores.entity.client.IronManArmorModel;
import atom.marvelores.entity.client.IronManArmorRenderer;
import atom.marvelores.entity.client.MjolnirProjectileModel;
import atom.marvelores.entity.client.MjolnirProjectileRenderer;
import atom.marvelores.entity.client.StormBreakerProjectileModel;
import atom.marvelores.entity.client.StormBreakerProjectileRenderer;
import atom.marvelores.item.ModItems;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ArmorRenderer;
import net.minecraft.core.WritableRegistry;

import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class MarvelOresClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {

        MenuScreens.register((WritableRegistry<MenuScreens.ScreenConstructor<?, ?>>) BuiltInClientRegistries.MENU_SCREEN, ModMenuTypes.CRUSHER_MENU, CrusherScreen::new);

        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.MJOLNIR, MjolnirProjectileRenderer::new);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER,ModEntities.STORMBREAKER, StormBreakerProjectileRenderer::new);

        ModelLayerRegistry.registerModelLayer(MjolnirProjectileModel.MJOLNIR, MjolnirProjectileModel::getTexturedModelData);
        ModelLayerRegistry.registerModelLayer(StormBreakerProjectileModel.STORMBREAKER, StormBreakerProjectileModel::getTexturedModelData);

        ModelLayerRegistry.registerModelLayer(IronManArmorModel.IRON_MAN_ARMOR, IronManArmorModel::getTexturedModelData);

        ArmorRenderer.register(
                context -> new IronManArmorRenderer(new IronManArmorModel(context.bakeLayer(IronManArmorModel.IRON_MAN_ARMOR))),
                ModItems.TITANE_HELMET,
                ModItems.TITANE_CHESTPLATE,
                ModItems.TITANE_LEGGINGS,
                ModItems.TITANE_BOOTS
        );
    }
}
