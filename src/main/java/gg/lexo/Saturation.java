package gg.lexo;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

/** Wendet je nach Config.saturation einen von 21 vorbereiteten Post-Effects an (0.0 .. 2.0 in 0.1er Schritten). */
public class Saturation {
	static int lastLevel = -1, timer;
	public static void tick(Minecraft mc) {
		if (mc.level == null) { lastLevel = -1; return; }
		int lvl = Math.max(0, Math.min(20, Math.round(Config.saturation * 10)));
		if (lvl == 10) {
			if (lastLevel != 10) { mc.gameRenderer.clearPostEffect(); lastLevel = 10; }
			return;
		}
		// Neu setzen bei Aenderung und alle 2 Sekunden, falls Vanilla den Effekt (z.B. Kamerawechsel) zurueckgesetzt hat
		if (lvl != lastLevel || ++timer >= 40) {
			timer = 0; lastLevel = lvl;
			mc.gameRenderer.setPostEffect(Identifier.fromNamespaceAndPath("lexoclient", "saturation_" + lvl));
		}
	}
}
