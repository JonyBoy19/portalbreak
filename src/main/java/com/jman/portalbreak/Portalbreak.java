package com.jman.portalbreak;

import com.jman.portalbreak.item.ModItems;
import net.fabricmc.api.ModInitializer;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.jman.portalbreak.item.PortalBreakCreativeTabs.PORTAL_BREAK_TAB;
import static com.jman.portalbreak.item.PortalBreakCreativeTabs.PORTAL_BREAK_TAB_KEY;

public class Portalbreak implements ModInitializer {
	public static final String MOD_ID = "portalbreak";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, PORTAL_BREAK_TAB_KEY, PORTAL_BREAK_TAB);

		ModItems.initialize();

		LOGGER.info("Hello Fabric world!");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
