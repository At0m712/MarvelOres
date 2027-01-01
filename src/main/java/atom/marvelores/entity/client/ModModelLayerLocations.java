package atom.marvelores.entity.client;

import atom.marvelores.MarvelOres;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

public class ModModelLayerLocations {
    public static final EntityModelLayer THANOS =
            new EntityModelLayer(Identifier.of(MarvelOres.MOD_ID, "thanos"), "main");
}
