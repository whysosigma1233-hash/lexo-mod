package gg.lexo.games;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

public class PongScreen extends Screen {
	static final int W = 240, H = 160, PH = 30;
	double bx = W / 2, by = H / 2, vx = 2.2, vy = 1.4, pl = H / 2, ai = H / 2;
	int sp, sa; boolean up, down;
	public PongScreen() { super(Component.literal("Pong")); }
	@Override public void tick() {
		if (up) pl -= 3; if (down) pl += 3;
		pl = Math.max(PH / 2, Math.min(H - PH / 2, pl));
		ai += Math.signum(by - ai) * 2.0; ai = Math.max(PH / 2, Math.min(H - PH / 2, ai));
		bx += vx; by += vy;
		if (by < 0 || by > H) vy = -vy;
		if (bx < 8 && Math.abs(by - pl) < PH / 2 + 2) { vx = Math.abs(vx) * 1.05; }
		if (bx > W - 8 && Math.abs(by - ai) < PH / 2 + 2) { vx = -Math.abs(vx) * 1.05; }
		if (bx < 0) { sa++; reset(); } if (bx > W) { sp++; reset(); }
	}
	void reset() { bx = W / 2; by = H / 2; vx = (Math.random() < .5 ? -1 : 1) * 2.2; vy = 1.4; }
	@Override public boolean keyPressed(net.minecraft.client.input.KeyEvent e) {
		if (e.key() == GLFW.GLFW_KEY_W || e.key() == GLFW.GLFW_KEY_UP) up = true;
		if (e.key() == GLFW.GLFW_KEY_S || e.key() == GLFW.GLFW_KEY_DOWN) down = true;
		return super.keyPressed(e);
	}
	@Override public boolean keyReleased(net.minecraft.client.input.KeyEvent e) {
		if (e.key() == GLFW.GLFW_KEY_W || e.key() == GLFW.GLFW_KEY_UP) up = false;
		if (e.key() == GLFW.GLFW_KEY_S || e.key() == GLFW.GLFW_KEY_DOWN) down = false;
		return super.keyReleased(e);
	}
	@Override public void render(GuiGraphics g, int mx, int my, float pt) {
		super.render(g, mx, my, pt);
		int ox = (width - W) / 2, oy = (height - H) / 2;
		g.fill(ox, oy, ox + W, oy + H, 0xFF000000);
		g.fill(ox + 2, (int) (oy + pl - PH / 2), ox + 6, (int) (oy + pl + PH / 2), 0xFFFFFFFF);
		g.fill(ox + W - 6, (int) (oy + ai - PH / 2), ox + W - 2, (int) (oy + ai + PH / 2), 0xFFFFFFFF);
		g.fill((int) (ox + bx - 2), (int) (oy + by - 2), (int) (ox + bx + 2), (int) (oy + by + 2), 0xFFFFFFFF);
		g.drawCenteredString(font, sp + " : " + sa, width / 2, oy - 12, 0xFFFFFFFF);
	}
}
