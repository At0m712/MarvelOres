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
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.LootTableLoadEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

public class ModEvents {
    private static final ResourceLocation SHORT_GRASS = ResourceLocation.withDefaultNamespace("blocks/short_grass");

    @EventBusSubscriber(modid = MarvelOres.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
    public static class ModBusEvents {
        @SubscribeEvent
        public static void registerAttributes(EntityAttributeCreationEvent event) {
            event.put(ModEntities.THANOS.get(), ThanosEntity.createAttributes().build());
        }
    }

    @EventBusSubscriber(modid = MarvelOres.MOD_ID)
    public static class GameBusEvents {
        @SubscribeEvent
        public static void onServerTick(ServerTickEvent.Post event) {
            InfinityStonePowers.tick(event.getServer());
        }

        @SubscribeEvent
        public static void onLootTableLoad(LootTableLoadEvent event) {
            if (SHORT_GRASS.equals(event.getName())) {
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
