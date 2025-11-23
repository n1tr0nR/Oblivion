package dev.rr.oblivion;

import dev.rr.oblivion.init.ModItems;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Oblivion implements ModInitializer {
	public static final String MOD_ID = "oblivion";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.init();
	}
}