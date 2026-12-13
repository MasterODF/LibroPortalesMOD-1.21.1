package net.masterodf.libroportalesmod.item;

import net.masterodf.libroportalesmod.LibroPortalesMod;
import net.masterodf.libroportalesmod.item.custom.PincelItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(LibroPortalesMod.MODID);


    public static final DeferredItem<Item> BODARITA_MINERAL = ITEMS.register("bodarita_mineral",
            () -> new Item( new Item.Properties()));

    public static final DeferredItem<Item> POLVO_BODARITA = ITEMS.register("bodarita_polvo",
            () -> new Item( new Item.Properties()));

    public static final DeferredItem<Item> PINCEL = ITEMS.register("pincel",
            () -> new PincelItem(new Item.Properties().stacksTo(1)));

    public static final DeferredItem<Item> COMPAS = ITEMS.register("compas",
            () -> new Item( new Item.Properties().stacksTo(1)));

    public static final DeferredItem<Item> RASQUETA = ITEMS.register("rasqueta",
            () -> new Item( new Item.Properties().stacksTo(1)));

    public static final DeferredItem<Item> REGLA = ITEMS.register("regla",
            () -> new Item( new Item.Properties().stacksTo(1)));

    public static final DeferredItem<Item> MEDIDOR_VANHAR = ITEMS.register("medidor_vanhar",
            () -> new Item( new Item.Properties().stacksTo(1)));

    public static final DeferredItem<Item> FRASCO_BODARITA = ITEMS.register("frasco_bodarita",
            () -> new Item( new Item.Properties().stacksTo(1)));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

}
