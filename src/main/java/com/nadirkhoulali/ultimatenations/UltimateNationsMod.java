package com.nadirkhoulali.ultimatenations;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import org.slf4j.Logger;

/**
 * Entrypoint for the Ultimate Nations Mod NeoForge module.
 */
@Mod(UltimateNationsMod.MOD_ID)
public final class UltimateNationsMod {
    /**
     * Stable NeoForge mod identifier.
     */
    public static final String MOD_ID = "ultimate_nations_mod";
    /**
     * Human-readable mod name.
     */
    public static final String MOD_NAME = "Ultimate Nations Mod";
    /**
     * Shared mod logger.
     */
    public static final Logger LOGGER = LogUtils.getLogger();

    /**
     * Registers common lifecycle listeners.
     *
     * @param modEventBus the mod-scoped event bus
     * @param modContainer the NeoForge mod container
     */
    public UltimateNationsMod(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("{} common setup complete.", MOD_NAME);
    }
}
