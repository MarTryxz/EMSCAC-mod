package com.martin.telefonochino;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

/**
 * Clase principal del mod.
 *
 * La anotacion @Mod le dice a Forge "este es el punto de entrada del mod con
 * este id". El id tiene que coincidir con mod_id de gradle.properties y con
 * la carpeta assets/telefonochino/.
 */
@Mod(TelefonoChino.MOD_ID)
public class TelefonoChino {

    public static final String MOD_ID = "telefonochino";

    public TelefonoChino(FMLJavaModLoadingContext context) {
        // El "mod event bus" es por donde Forge manda los eventos de arranque
        // (registro de items, bloques, texturas...).
        IEventBus modEventBus = context.getModEventBus();

        // Damos de alta nuestros items.
        ModItems.register(modEventBus);

        // Nos suscribimos al evento que rellena las pestanas del creativo.
        modEventBus.addListener(this::agregarAlCreativo);
    }

    /**
     * Mete el telefono en la pestana "Herramientas y utilidades" del creativo.
     * Sin esto el item existe, pero solo se puede conseguir con /give.
     */
    private void agregarAlCreativo(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ModItems.TELEFONO_CHINO.get());
        }
    }
}
