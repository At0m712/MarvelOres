package atom.marvelores.mixin;

import atom.marvelores.MarvelOres;
import atom.marvelores.item.ModItems;
import net.minecraft.client.renderer.ItemModelShaper;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ItemRenderer.class)
public abstract class ItemRendererMixin {
    @Shadow
    @Final
    private ItemModelShaper itemModelShaper;

    @ModifyVariable(
            method = "render(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;ZLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IILnet/minecraft/client/resources/model/BakedModel;)V",
            at = @At(value = "HEAD"),
            argsOnly = true
    )
    public BakedModel marvelores$swap3dModels(BakedModel bakedModel, ItemStack stack, ItemDisplayContext displayContext) {
        if (displayContext != ItemDisplayContext.GUI) {
            if (stack.is(ModItems.URU_HAMMER.get())) {
                return this.itemModelShaper.getModelManager().getModel(new ResourceLocation(MarvelOres.MOD_ID, "item/uru_hammer_3d"));
            }
            if (stack.is(ModItems.URU_AXE.get())) {
                return this.itemModelShaper.getModelManager().getModel(new ResourceLocation(MarvelOres.MOD_ID, "item/uru_axe_3d"));
            }
            if (stack.is(ModItems.URU_DOUBLESWORD.get())) {
                return this.itemModelShaper.getModelManager().getModel(new ResourceLocation(MarvelOres.MOD_ID, "item/uru_doublesword_3d"));
            }
            if (stack.is(ModItems.THANOS_GAUNTLET.get())) {
                return this.itemModelShaper.getModelManager().getModel(new ResourceLocation(MarvelOres.MOD_ID, "item/thanos_gauntlet_3d"));
            }
        }
        return bakedModel;
    }
}
