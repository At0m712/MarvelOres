package atom.marvelores.entity.client;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

public class ThanosRenderState extends LivingEntityRenderState {
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState attack1AnimationState = new AnimationState();
    public final AnimationState attack2AnimationState = new AnimationState();
    public final AnimationState throwHelmetAnimationState = new AnimationState();

    public Vec3 eyePosition;
    public @Nullable Vec3 attackTargetPosition;

    public boolean hasHelmet = true;

    public ThanosRenderState() {
        this.eyePosition = Vec3.ZERO;
    }
}
