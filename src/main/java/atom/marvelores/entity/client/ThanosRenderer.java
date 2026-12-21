package atom.marvelores.entity.client;

import atom.marvelores.MarvelOres;

import atom.marvelores.entity.custom.ThanosEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class ThanosRenderer extends MobRenderer<ThanosEntity, ThanosRenderState, ThanosModel> {
    public ThanosRenderer(EntityRendererProvider.Context context) {
        super(context, new ThanosModel(context.bakeLayer(ModModelLayerLocations.THANOS)), 0.45f);
    }

    @Override
    public Identifier getTextureLocation(ThanosRenderState state) {
        return Identifier.fromNamespaceAndPath(MarvelOres.MOD_ID, "textures/entity/thanos/thanos.png");
    }

    @Override
    public ThanosRenderState createRenderState() {
        return new ThanosRenderState();
    }

    @Override
    public void extractRenderState(ThanosEntity entity, ThanosRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);

        state.idleAnimationState.copyFrom(entity.idleAnimationState);
        state.attack1AnimationState.copyFrom(entity.attack1AnimationState);
        state.attack2AnimationState.copyFrom(entity.attack2AnimationState);
        state.throwHelmetAnimationState.copyFrom(entity.throwHelmetAnimationState);

        state.hasHelmet = entity.hasHelmet();
    }
}