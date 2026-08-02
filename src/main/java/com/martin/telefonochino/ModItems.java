package com.martin.telefonochino;

import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/**
 * Aqui se declaran todos los items del mod.
 *
 * DeferredRegister es la forma recomendada en Forge: en vez de crear los items
 * de inmediato, se apuntan en una lista y Forge los crea en el momento correcto
 * del arranque del juego.
 */
public class ModItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, TelefonoChino.MOD_ID);

    /**
     * El id de registro sera "telefonochino:telefono_chino".
     * Ese mismo nombre es el que buscan:
     *   - el modelo: assets/telefonochino/models/item/telefono_chino.json
     *   - la traduccion: la clave "item.telefonochino.telefono_chino" en los .json de lang
     */
    public static final RegistryObject<Item> TELEFONO_CHINO = ITEMS.register(
            "telefono_chino",
            () -> new Item(new Item.Properties().stacksTo(1)) // no apilable, como un objeto unico
    );

    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}
