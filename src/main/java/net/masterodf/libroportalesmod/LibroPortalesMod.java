package net.masterodf.libroportalesmod;

import com.mojang.logging.LogUtils;
import net.masterodf.libroportalesmod.block.ModBlocks;
import net.masterodf.libroportalesmod.item.ModCreativeModTabs;
import net.masterodf.libroportalesmod.item.ModItems;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import org.slf4j.Logger;

@Mod(LibroPortalesMod.MODID)
public class LibroPortalesMod {
    public static final String MODID = "masterodflibroportalesmod";
    public static final Logger LOGGER = LogUtils.getLogger();

    public LibroPortalesMod(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);

        ModCreativeModTabs.register(modEventBus);
        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);

        modEventBus.addListener(this::addCreative);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(ModItems.BODARITA_MINERAL);
            event.accept(ModItems.POLVO_BODARITA);
            event.accept(ModItems.PINCEL);
            event.accept(ModItems.COMPAS);
            event.accept(ModItems.RASQUETA);
            event.accept(ModItems.REGLA);
            event.accept(ModItems.MEDIDOR_VANHAR);
            event.accept(ModItems.FRASCO_BODARITA);
        }
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            event.accept(ModBlocks.MORTERO);
            event.accept(ModBlocks.DEEPSLATE_BODARITA_ORE);
            event.accept(ModBlocks.BODARITA_ORE);
        }
    }
}