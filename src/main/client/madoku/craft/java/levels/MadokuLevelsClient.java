package madoku.craft.java.levels;

import madoku.craft.java.core.menu.MenuAPIManager;
import madoku.craft.java.core.menu.MenuEntry;
import madoku.craft.java.core.menu.LevelsMenuAPIManager;
import madoku.craft.java.core.menu.LevelsMenuClientAPIManager;
import madoku.craft.java.core.attribute.PlayerAttributeAPIManager;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.resources.ResourceLocation;

public final class MadokuLevelsClient {
	private static boolean initialized = false;

	private MadokuLevelsClient() {
	}

	public static void initialize() {
		if (initialized) {
			return;
		}

		LevelsMenuAPIManager.registerProvider(new MadokuLevelsMenuProvider());
		PlayerAttributeAPIManager.registerProvider(new MadokuLevelsClientMiningSpeedProvider());
		MenuAPIManager.registerEntry(new MenuEntry(
			"levels",
			"menu.madoku-craft.levels",
			texture("madoku-menu/main-menu/levels-button.png"),
			texture("madoku-menu/main-menu/levels-button-highlighted.png"),
			30,
			client -> LevelsMenuClientAPIManager.open()
		));
		ClientPlayNetworking.registerGlobalReceiver(LevelsPayloadAPIManager.Payload.TYPE, (payload, context) ->
			MadokuLevelsClientState.applyPayload(payload)
		);
		ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> MadokuLevelsClientState.clear());
		initialized = true;
	}

	private static ResourceLocation texture(String path) {
		return ResourceLocation.fromNamespaceAndPath("madoku-craft", "textures/" + path);
	}

	public static void requestStatUpgrade(LevelStat stat) {
		if (stat == null) {
			return;
		}

		ClientPlayNetworking.send(new LevelsPayloadAPIManager.LevelUpPayload(stat.id()));
	}
}
