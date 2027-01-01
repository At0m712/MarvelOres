package atom.marvelores.data;

import atom.marvelores.MarvelOres;
import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.component.ComponentType;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.function.ValueLists;

import java.util.function.IntFunction;
import java.util.function.UnaryOperator;

public class ModDataComponents {

    public enum InfinityStones implements StringIdentifiable {
        TIME(0, "time"),
        POWER(1, "power"),
        SPACE(2, "space"),
        REALITY(3, "reality"),
        SOUL(4, "soul"),
        MIND(5, "mind");

        private final int id;
        private final String name;
        private static final InfinityStones[] VALUES = values();

        public static final Codec<InfinityStones> CODEC = StringIdentifiable.createCodec(InfinityStones::values);
        public static final IntFunction<InfinityStones> BY_ID = ValueLists.createIndexToValueFunction(
                r -> r.id, values(), TIME);
        public static final PacketCodec<ByteBuf, InfinityStones> PACKET_CODEC = PacketCodecs.indexed(BY_ID, r -> r.id);

        InfinityStones(final int id, final String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public String asString() {
            return this.name;
        }

        public InfinityStones cycle() {
            return VALUES[(this.ordinal() + 1) % VALUES.length];
        }
    }

    public static final ComponentType<InfinityStones> STONES = register("stones",
            builder -> builder.codec(InfinityStones.CODEC).packetCodec(InfinityStones.PACKET_CODEC));

    private static <T> ComponentType<T> register(String name, UnaryOperator<ComponentType.Builder<T>> builderOperator) {
        return Registry.register(Registries.DATA_COMPONENT_TYPE, Identifier.of(MarvelOres.MOD_ID, name),
                builderOperator.apply(ComponentType.builder()).build());
    }

    public static void registerDataComponents() {
        MarvelOres.LOGGER.info("Registering Data Components for " + MarvelOres.MOD_ID);
    }
}
