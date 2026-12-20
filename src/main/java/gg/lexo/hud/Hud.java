package gg.lexo.hud;
import gg.lexo.Config;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.Identifier;

public class Hud {
	static final java.util.ArrayDeque<Long> clicks = new java.util.ArrayDeque<>();
	static boolean lastAttack;
	public static void register() {
		HudElementRegistry.attachElementAfter(VanillaHudElements.MISC_OVERLAYS, Identifier.fromNamespaceAndPath("lexoclient", "hud"), (g, tick) -> render(g));
	}
	public static void tick(Minecraft mc) {
		boolean now = mc.options.keyAttack.isDown();
		if (now && !lastAttack) clicks.add(System.currentTimeMillis());
		lastAttack = now;
		long t = System.currentTimeMillis();
		while (!clicks.isEmpty() && t - clicks.peek() > 1000) clicks.poll();
	}
	static void render(GuiGraphics g) {
		Minecraft mc = Minecraft.getInstance();
		if (mc.player == null || mc.options.hideGui) return;
		int y = 4;
		g.drawString(mc.font, "LEXO CLIENT", g.guiWidth() - mc.font.width("LEXO CLIENT") - 4, 4, 0xFF9B30FF, true);
		if (Config.showFps) g.drawString(mc.font, mc.getFps() + " FPS", 4, y, 0xFFFFFFFF, true); y += 10;
		if (Config.showCps) g.drawString(mc.font, clicks.size() + " CPS", 4, y, 0xFFFFFFFF, true); y += 10;
		if (Config.showCoords) g.drawString(mc.font, String.format("XYZ %.1f %.1f %.1f", mc.player.getX(), mc.player.getY(), mc.player.getZ()), 4, y, 0xFFFFFFFF, true);
		if (Config.showKeystrokes) {
			int bx = 10, by = g.guiHeight() - 70;
			key(g, mc, "W", mc.options.keyUp.isDown(), bx + 22, by);
			key(g, mc, "A", mc.options.keyLeft.isDown(), bx, by + 22);
			key(g, mc, "S", mc.options.keyDown.isDown(), bx + 22, by + 22);
			key(g, mc, "D", mc.options.keyRight.isDown(), bx + 44, by + 22);
		}
	}
	static void key(GuiGraphics g, Minecraft mc, String s, boolean down, int x, int y) {
		g.fill(x, y, x + 20, y + 20, down ? 0xAAFFFFFF : 0x88000000);
		g.drawString(mc.font, s, x + 7, y + 6, down ? 0xFF000000 : 0xFFFFFFFF, false);
	}
}
