package gg.lexo;
import com.mojang.blaze3d.platform.InputConstants;
import gg.lexo.hud.Hud;
import gg.lexo.screen.MenuScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public class LexoClient implements ClientModInitializer {
	public static KeyMapping MENU, ZOOM, FULLBRIGHT;
	static final KeyMapping.Category CAT = KeyMapping.Category.register(Identifier.fromNamespaceAndPath("lexoclient", "main"));
	@Override public void onInitializeClient() {
		MENU = KeyMappingHelper.registerKeyMapping(new KeyMapping("key.lexoclient.menu", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, CAT));
		ZOOM = KeyMappingHelper.registerKeyMapping(new KeyMapping("key.lexoclient.zoom", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_C, CAT));
		FULLBRIGHT = KeyMappingHelper.registerKeyMapping(new KeyMapping("key.lexoclient.fullbright", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_G, CAT));
		Config.load();
		Hud.register();
		ClientTickEvents.END_CLIENT_TICK.register(mc -> {
			while (MENU.consumeClick()) mc.setScreen(new MenuScreen());
			while (FULLBRIGHT.consumeClick()) Config.fullbright = !Config.fullbright;
			Config.zooming = ZOOM.isDown();
			Hud.tick(mc);
			Saturation.tick(mc);
		});
	}
}
