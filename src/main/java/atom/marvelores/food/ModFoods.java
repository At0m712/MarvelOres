package atom.marvelores.food;

import net.minecraft.component.type.ConsumableComponent;
import net.minecraft.component.type.ConsumableComponents;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.consume.ApplyEffectsConsumeEffect;

import java.util.List;

public class ModFoods {
    public static final FoodComponent HEARTSHAPEDSOUP = new FoodComponent.Builder()
            .nutrition(3)
            .saturationModifier(0.25f)
            .alwaysEdible()
            .build();

    public static final ConsumableComponent HEARTSHAPEDSOUP_CONSUMABLE = ConsumableComponents.food()
            .consumeSeconds(1f)
            .consumeEffect(new ApplyEffectsConsumeEffect(List.of(
                    new StatusEffectInstance(StatusEffects.STRENGTH, 3000, 1),
                    new StatusEffectInstance(StatusEffects.SPEED, 3000, 0),
                    new StatusEffectInstance(StatusEffects.JUMP_BOOST, 3000, 1),
                    new StatusEffectInstance(StatusEffects.HASTE, 3000, 0),
                    new StatusEffectInstance(StatusEffects.RESISTANCE, 3000, 0),
                    new StatusEffectInstance(StatusEffects.REGENERATION, 3000, 0),
                    new StatusEffectInstance(StatusEffects.HEALTH_BOOST, 3000, 0),
                    new StatusEffectInstance(StatusEffects.SATURATION, 3000, 0),
                    new StatusEffectInstance(StatusEffects.NIGHT_VISION, 3000, 0)
            )))
            .build();
}
