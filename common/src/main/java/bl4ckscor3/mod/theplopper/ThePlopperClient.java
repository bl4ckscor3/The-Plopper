package bl4ckscor3.mod.theplopper;

import bl4ckscor3.mod.theplopper.block.PlopperMenu;
import bl4ckscor3.mod.theplopper.client.PlopperScreen;
import bl4ckscor3.mod.theplopper.lib.ClientPlatform;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;

public class ThePlopperClient {
	private static ClientPlatform platform;

	public synchronized static void initialize(ClientPlatform platform) {
		if (ThePlopperClient.platform != null) {
			throw new IllegalArgumentException(ThePlopper.MODID + " client platform has already been initialized");
		}

		ThePlopperClient.platform = platform;
		platform.register(ClientRegistries.MENU_SCREEN, () -> (MenuScreens.ScreenConstructor<PlopperMenu, PlopperScreen>) PlopperScreen::new, "plopper");
	}

	public static ClientPlatform platform() {
		return platform;
	}
}
