package atom.marvelores.custom;

import atom.marvelores.MarvelOres;
import atom.marvelores.custom.menu.CrusherMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(ForgeRegistries.MENU_TYPES, MarvelOres.MOD_ID);

    public static final RegistryObject<MenuType<CrusherMenu>> CRUSHER_MENU =
            MENUS.register("crusher_menu", () -> IForgeMenuType.create((windowId, inv, data) -> new CrusherMenu(windowId, inv, data.readBlockPos())));

    public static void register(IEventBus eventBus) {
        MENUS.register(eventBus);
    }
}
