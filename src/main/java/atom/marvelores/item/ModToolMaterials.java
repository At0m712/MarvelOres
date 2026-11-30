package atom.marvelores.item;

import atom.marvelores.util.ModTags;
import com.google.common.base.Suppliers;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.function.Supplier;

public enum ModToolMaterials implements Tier {
    VIBRANIUM(4, 2500, 10.0F, 5.0F, 18, () -> Ingredient.of(ModTags.Items.VIBRANIUM_REPAIR)),
    ADAMANTIUM(4, 8000, 12.0F, 5.5F, 20, () -> Ingredient.of(ModTags.Items.ADAMANTIUM_REPAIR)),
    TITANE(4, 1200, 9.0F, 4.5F, 12, () -> Ingredient.of(ModTags.Items.TITANE_REPAIR)),
    URU(4, 100000, 15.0F, 8.0F, 30, () -> Ingredient.of(ModTags.Items.URU_REPAIR));

    private final int level;
    private final int uses;
    private final float speed;
    private final float damage;
    private final int enchantmentValue;
    private final Supplier<Ingredient> repairIngredient;

    ModToolMaterials(int level, int uses, float speed, float damage, int enchantmentValue, Supplier<Ingredient> repairIngredient) {
        this.level = level;
        this.uses = uses;
        this.speed = speed;
        this.damage = damage;
        this.enchantmentValue = enchantmentValue;
        this.repairIngredient = Suppliers.memoize(repairIngredient::get);
    }

    @Override
    public int getUses() {
        return this.uses;
    }

    @Override
    public float getSpeed() {
        return this.speed;
    }

    @Override
    public float getAttackDamageBonus() {
        return this.damage;
    }

    @Override
    public int getLevel() {
        return this.level;
    }

    @Override
    public int getEnchantmentValue() {
        return this.enchantmentValue;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return this.repairIngredient.get();
    }
}
