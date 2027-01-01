package atom.marvelores.food;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class ModFoods {
    public static final FoodProperties HEARTSHAPEDSOUP = new FoodProperties.Builder()
            .nutrition(3)
            .saturationMod(0.25f)
            .alwaysEat()
            .fast()
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_BOOST, 3000, 1), 1.0f)
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 3000, 0), 1.0f)
            .effect(() -> new MobEffectInstance(MobEffects.JUMP, 3000, 1), 1.0f)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 3000, 0), 1.0f)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 3000, 0), 1.0f)
            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 3000, 0), 1.0f)
            .effect(() -> new MobEffectInstance(MobEffects.HEALTH_BOOST, 3000, 0), 1.0f)
            .effect(() -> new MobEffectInstance(MobEffects.SATURATION, 3000, 0), 1.0f)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, 3000, 0), 1.0f)
            .build();
}
