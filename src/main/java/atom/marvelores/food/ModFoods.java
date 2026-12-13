package atom.marvelores.food;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

import java.util.List;

public class ModFoods {
    public static final FoodProperties HEARTSHAPEDSOUP = new FoodProperties.Builder().nutrition(3).saturationModifier(0.25f).alwaysEdible().build();

    public static final Consumable HEARTSHAPEDSOUP_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(1f).onConsume(new ApplyStatusEffectsConsumeEffect(List.of(new MobEffectInstance(MobEffects.STRENGTH, 3000, 1), new MobEffectInstance(MobEffects.SPEED, 3000, 0), new MobEffectInstance(MobEffects.JUMP_BOOST, 3000, 1), new MobEffectInstance(MobEffects.HASTE, 3000, 0),new MobEffectInstance(MobEffects.RESISTANCE, 3000, 0),new MobEffectInstance(MobEffects.REGENERATION, 3000, 0),new MobEffectInstance(MobEffects.HEALTH_BOOST, 3000, 0),new MobEffectInstance(MobEffects.SATURATION, 3000, 0),new MobEffectInstance(MobEffects.NIGHT_VISION, 3000, 0)))).build();

}
