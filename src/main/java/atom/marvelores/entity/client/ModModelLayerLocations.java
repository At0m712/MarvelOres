package atom.marvelores.entity.client;

import atom.marvelores.MarvelOres;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.Identifier;

public class ModModelLayerLocations {
    public static final ModelLayerLocation THANOS =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath(MarvelOres.MOD_ID, "thanos"), "main");
}
