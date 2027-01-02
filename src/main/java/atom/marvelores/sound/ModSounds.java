package atom.marvelores.sound;

import atom.marvelores.MarvelOres;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {
    public static final SoundEvent THANOS_AMBIENT = registerSoundEvent("thanos_ambient");
    public static final SoundEvent THANOS_HURT    = registerSoundEvent("thanos_hurt");
    public static final SoundEvent THANOS_DEATH   = registerSoundEvent("thanos_death");
    public static final SoundEvent THANOS_MELEE   = registerSoundEvent("thanos_melee");
    public static final SoundEvent THANOS_SPAWN   = registerSoundEvent("thanos_spawn");

    private static SoundEvent registerSoundEvent(String name) {
        Identifier id = Identifier.fromNamespaceAndPath(MarvelOres.MOD_ID, name);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
    }

    public static void registerSounds() {
        MarvelOres.LOGGER.info("Registering Mod Sounds for " + MarvelOres.MOD_ID);
    }
}
