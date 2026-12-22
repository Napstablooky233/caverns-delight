package com.cavernsdelight;

import com.cavernsdelight.registry.CDBlocks;
import com.cavernsdelight.registry.CDCreativeTab;
import com.cavernsdelight.registry.CDItems;
import com.cavernsdelight.registry.CDStructures;
import com.mojang.logging.LogUtils;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

/**
 * Main entry point of Cavern's Delight.
 * <p>
 * A cozy underground / cave culinary expansion for Farmer's Delight.
 */
@Mod(CavernsDelight.MODID)
public class CavernsDelight {
    /** The mod id, must match the entry in META-INF/mods.toml. */
    public static final String MODID = "cavernsdelight";

    /** Shared logger. */
    public static final Logger LOGGER = LogUtils.getLogger();

    public CavernsDelight() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        // Register our deferred registers onto the mod event bus.
        CDBlocks.BLOCKS.register(modEventBus);
        CDItems.ITEMS.register(modEventBus);
        CDCreativeTab.CREATIVE_MODE_TABS.register(modEventBus);
        CDStructures.STRUCTURE_TYPES.register(modEventBus);
        CDStructures.STRUCTURE_PIECES.register(modEventBus);

        LOGGER.info("Cavern's Delight is digging in!");
    }
}
