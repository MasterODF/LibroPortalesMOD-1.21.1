package net.masterodf.libroportalesmod.item;

import net.masterodf.libroportalesmod.LibroPortalesMod;
import net.masterodf.libroportalesmod.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;


public class ModCreativeModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, LibroPortalesMod.MODID);

    public static final Supplier<CreativeModeTab> LIBRO_PORTALES_TAB = CREATIVE_MODE_TAB.register("libro_portales_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.FRASCO_BODARITA.get()))
                    .title(Component.translatable("creativetab.masterodflibroportalesmod.libroportales"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.BODARITA_MINERAL);
                        output.accept(ModItems.COMPAS);
                        output.accept(ModItems.FRASCO_BODARITA);
                        output.accept(ModItems.MEDIDOR_VANHAR);
                        output.accept(ModItems.PINCEL);
                        output.accept(ModItems.POLVO_BODARITA);
                        output.accept(ModItems.RASQUETA);
                        output.accept(ModItems.REGLA);
                        output.accept(ModBlocks.BODARITA_ORE);
                        output.accept(ModBlocks.DEEPSLATE_BODARITA_ORE);
                        output.accept(ModBlocks.MORTERO);
                    }).build());

    public static void register(IEventBus eventBus){
        CREATIVE_MODE_TAB.register(eventBus);
    }

}