package madoku.craft.levels;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MadokuCraftLevels implements ModInitializer {
	public static final String MOD_ID = "madoku-craft-levels";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Madoku Craft Levels initialized.");
	}
}
