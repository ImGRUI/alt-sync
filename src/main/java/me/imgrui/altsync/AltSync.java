package me.imgrui.altsync;

import me.imgrui.altsync.config.AltSyncConfig;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AltSync implements ModInitializer {
	public static final String MOD_ID = "alt-sync";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	private static final FabricLoader fabricLoader = FabricLoader.getInstance();

	public static final boolean voxyLoaded = fabricLoader.isModLoaded("voxy");
	public static final boolean malilibLoaded = fabricLoader.isModLoaded("malilib");
	public static final boolean xaeroWorldMapLoaded = fabricLoader.isModLoaded("xaeroworldmap");
	public static final boolean xaeroMinimapLoaded = fabricLoader.isModLoaded("xaerominimap");
	public static final boolean bobbyLoaded = fabricLoader.isModLoaded("bobby");
	public static final boolean voxelMapLoaded = fabricLoader.isModLoaded("voxelmap");

	@Override
	public void onInitialize() {
		LOGGER.info("[Alt Sync] Loading Alt Sync");
		AltSyncConfig.CONFIG.load();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
