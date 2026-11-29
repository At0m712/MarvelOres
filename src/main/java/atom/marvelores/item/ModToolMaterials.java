package atom.marvelores.item;

import atom.marvelores.util.ModTags;
import com.google.common.base.Suppliers;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;

import java.util.function.Supplier;

public enum ModToolMaterials implements Tier {
    VIBRANIUM(ModTags.Blocks.INCORRECT_FOR_VIBRANIUM_TOOL, 2500, 10.0F, 5.0F, 18, () -> Ingredient.of(ModTags.Items.VIBRANIUM_REPAIR)),
    ADAMANTIUM(ModTags.Blocks.INCORRECT_FOR_ADAMANTIUM_TOOL, 8000, 12.0F, 5.5F, 20, () -> Ingredient.of(ModTags.Items.ADAMANTIUM_REPAIR)),
    TITANE(ModTags.Blocks.INCORRECT_FOR_TITANE_TOOL, 1200, 9.0F, 4.5F, 12, () -> Ingredient.of(ModTags.Items.TITANE_REPAIR)),
    URU(ModTags.Blocks.INCORRECT_FOR_URU_TOOL, 100000, 15.0F, 8.0F, 30, () -> Ingredient.of(ModTags.Items.URU_REPAIR));

    private final TagKey<Block> incorrectBlocksForDrops;
    private final int uses;
    private final float speed;
    private final float damage;
    private final int enchantmentValue;
    private final Supplier<Ingredient> repairIngredient;

    ModToolMaterials(TagKey<Block> incorrectBlocksForDrops, int uses, float speed, float damage, int enchantmentValue, Supplier<Ingredient> repairIngredient) {
        this.incorrectBlocksForDrops = incorrectBlocksForDrops;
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
    public TagKey<Block> getIncorrectBlocksForDrops() {
        return this.incorrectBlocksForDrops;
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
