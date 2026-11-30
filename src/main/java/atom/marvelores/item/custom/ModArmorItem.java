package atom.marvelores.item.custom;

import atom.marvelores.entity.client.IronManArmorModel;
import atom.marvelores.item.ModArmorMaterials;
import com.google.common.collect.ImmutableMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class ModArmorItem extends ArmorItem {
    private static final Map<ArmorMaterial, List<MobEffectInstance>> MATERIAL_TO_EFFECT_MAP =
            (new ImmutableMap.Builder<ArmorMaterial, List<MobEffectInstance>>())
                    .put(ModArmorMaterials.VIBRANIUM,
                            List.of(new MobEffectInstance(MobEffects.DIG_SPEED, 400, 0, false, false),
                                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 400, 0, false, false)))
                    .put(ModArmorMaterials.ADAMANTIUM,
                            List.of(new MobEffectInstance(MobEffects.DIG_SPEED, 400, 1, false, false),
                                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 400, 1, false, false)))
                    .put(ModArmorMaterials.TITANE,
                            List.of(new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1, false, false),
                                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 400, 1, false, false)))
                    .build();

    public ModArmorItem(ArmorMaterial material, Type type, Properties properties) {
        super(material, type, properties);
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        if (this.getMaterial() == ModArmorMaterials.TITANE) {
            consumer.accept(new IClientItemExtensions() {
                private IronManArmorModel model;

                @Override
                public @NotNull HumanoidModel<?> getHumanoidArmorModel(LivingEntity livingEntity, ItemStack itemStack, EquipmentSlot equipmentSlot, HumanoidModel<?> original) {
                    if (this.model == null) {
                        this.model = new IronManArmorModel(Minecraft.getInstance().getEntityModels().bakeLayer(IronManArmorModel.IRON_MAN_ARMOR));
                    }
                    this.model.setupVisibility(equipmentSlot);
                    return this.model;
                }
            });
        }
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
        if (!level.isClientSide()) {
            if (entity instanceof Player player) {
                if (hasFullSuitOfArmorOn(player)) {
                    evaluateArmorEffects(player);
                }
            }
        }
        super.inventoryTick(stack, level, entity, slotId, isSelected);
    }

    private void evaluateArmorEffects(Player player) {
        for (Map.Entry<ArmorMaterial, List<MobEffectInstance>> entry : MATERIAL_TO_EFFECT_MAP.entrySet()) {
            ArmorMaterial mapArmorMaterial = entry.getKey();
            List<MobEffectInstance> mapStatusEffects = entry.getValue();

            if (hasCorrectArmorOn(mapArmorMaterial, player)) {
                addStatusEffectForMaterial(player, mapStatusEffects);
            }
        }
    }

    private void addStatusEffectForMaterial(Player player, List<MobEffectInstance> mapStatusEffect) {
        for (MobEffectInstance instance : mapStatusEffect) {
            MobEffectInstance current = player.getEffect(instance.getEffect());
            if (current == null || current.getDuration() <= 220) {
                player.addEffect(new MobEffectInstance(
                        instance.getEffect(),
                        instance.getDuration(),
                        instance.getAmplifier(),
                        instance.isAmbient(),
                        instance.isVisible()
                ));
            }
        }
    }

    private boolean hasFullSuitOfArmorOn(Player player) {
        ItemStack boots = player.getInventory().getArmor(0);
        ItemStack leggings = player.getInventory().getArmor(1);
        ItemStack chestplate = player.getInventory().getArmor(2);
        ItemStack helmet = player.getInventory().getArmor(3);

        return !helmet.isEmpty() && !chestplate.isEmpty()
                && !leggings.isEmpty() && !boots.isEmpty();
    }

    private boolean hasCorrectArmorOn(ArmorMaterial material, Player player) {
        for (ItemStack armorStack : player.getInventory().armor) {
            if (!(armorStack.getItem() instanceof ArmorItem)) {
                return false;
            }
        }

        ArmorItem boots = ((ArmorItem) player.getInventory().getArmor(0).getItem());
        ArmorItem leggings = ((ArmorItem) player.getInventory().getArmor(1).getItem());
        ArmorItem chestplate = ((ArmorItem) player.getInventory().getArmor(2).getItem());
        ArmorItem helmet = ((ArmorItem) player.getInventory().getArmor(3).getItem());

        return helmet.getMaterial() == material && chestplate.getMaterial() == material &&
                leggings.getMaterial() == material && boots.getMaterial() == material;
    }
}
