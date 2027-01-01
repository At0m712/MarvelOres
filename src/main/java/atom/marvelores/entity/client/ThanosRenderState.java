package atom.marvelores.entity.client;

import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.AnimationState;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.Nullable;

public class ThanosRenderState extends LivingEntityRenderState {
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState attack1AnimationState = new AnimationState();
    public final AnimationState attack2AnimationState = new AnimationState();
    public final AnimationState throwHelmetAnimationState = new AnimationState();

    public boolean hasHelmet = true;
    public Vec3d eyePosition = Vec3d.ZERO;
    public @Nullable Vec3d attackTargetPosition = null;
}
