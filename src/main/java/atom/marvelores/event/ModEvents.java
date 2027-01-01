package atom.marvelores.event;

import atom.marvelores.MarvelOres;
import atom.marvelores.entity.ModEntities;
import atom.marvelores.entity.custom.ThanosEntity;
import atom.marvelores.item.ModItems;
import atom.marvelores.item.custom.InfinityStonePowers;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

public class ModEvents {
    private static final ResourceLocation GRASS_LOOT = new ResourceLocation("minecraft", "blocks/grass");

    @Mod.EventBusSubscriber(modid = MarvelOres.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class ModBusEvents {
        @SubscribeEvent
        public static void registerAttributes(EntityAttributeCreationEvent event) {
            event.put(ModEntities.THANOS.get(), ThanosEntity.createAttributes().build());
        }
    }

    @Mod.EventBusSubscriber(modid = MarvelOres.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
    public static class ForgeBusEvents {
        @SubscribeEvent
        public static void onServerTick(TickEvent.ServerTickEvent event) {
            if (event.phase == TickEvent.Phase.END) {
                InfinityStonePowers.tick(event.getServer());
            }
        }

        @SubscribeEvent
        public static void onLootTableLoad(LootTableLoadEvent event) {
            if (GRASS_LOOT.equals(event.getName())) {
                event.getTable().addPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .when(LootItemRandomChanceCondition.randomChance(0.001f))
                        .add(LootItem.lootTableItem(ModItems.HEARTSHAPED_SEEDS.get()))
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0f, 2.0f)))
                        .build());
            }
        }
    }
}
