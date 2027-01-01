package atom.marvelores.data;

import atom.marvelores.MarvelOres;
import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.StringRepresentable;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.IntFunction;

public class ModDataComponents {
    public static final DeferredRegister.DataComponents DATA_COMPONENT_TYPES =
            DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, MarvelOres.MOD_ID);

    public enum InfinityStones implements StringRepresentable {
        TIME(0, "time"),
        POWER(1, "power"),
        SPACE(2, "space"),
        REALITY(3, "reality"),
        SOUL(4, "soul"),
        MIND(5, "mind");

        private final int id;
        private final String name;
        private static final InfinityStones[] VALUES = values();

        public static final Codec<InfinityStones> CODEC = StringRepresentable.fromValues(InfinityStones::values);
        public static final IntFunction<InfinityStones> BY_ID = ByIdMap.continuous(r -> r.id, values(), ByIdMap.OutOfBoundsStrategy.ZERO);
        public static final StreamCodec<ByteBuf, InfinityStones> STREAM_CODEC = ByteBufCodecs.idMapper(BY_ID, r -> r.id);

        InfinityStones(final int id, final String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public String getSerializedName() {
            return this.name;
        }

        public InfinityStones cycle() {
            return VALUES[(this.ordinal() + 1) % VALUES.length];
        }
    }

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<InfinityStones>> STONES =
            DATA_COMPONENT_TYPES.registerComponentType("stones",
                    builder -> builder.persistent(InfinityStones.CODEC).networkSynchronized(InfinityStones.STREAM_CODEC));

    public static void register(IEventBus eventBus) {
        DATA_COMPONENT_TYPES.register(eventBus);
    }
}
