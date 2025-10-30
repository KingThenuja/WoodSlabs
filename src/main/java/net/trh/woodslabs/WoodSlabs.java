package net.trh.woodslabs;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WoodSlabs implements ModInitializer {
	public static final String MOD_ID = "ws";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		block.initialize();
	}
}