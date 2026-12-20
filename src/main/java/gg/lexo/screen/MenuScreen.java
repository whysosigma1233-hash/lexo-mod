package gg.lexo.screen;
import gg.lexo.Config;
import gg.lexo.games.PongScreen;
import gg.lexo.games.TetrisScreen;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class MenuScreen extends Screen {
	static final int PURPLE = 0xFF9B30FF, PANEL = 0xF0100818;
	public MenuScreen() { super(Component.literal("LEXO Client")); }
	@Override protected void init() {
		int x = width / 2 - 100, y = height / 4 - 4;
		add("FPS", () -> Config.showFps, v -> Config.showFps = v, x, y);
		add("CPS", () -> Config.showCps, v -> Config.showCps = v, x, y + 22);
		add("Koordinaten", () -> Config.showCoords, v -> Config.showCoords = v, x, y + 44);
		add("Keystrokes", () -> Config.showKeystrokes, v -> Config.showKeystrokes = v, x, y + 66);
		add("Fullbright", () -> Config.fullbright, v -> Config.fullbright = v, x, y + 88);
		add("Lokale Cape", () -> Config.localCape, v -> Config.localCape = v, x, y + 110);
		addRenderableWidget(new AbstractSliderButton(x, y + 132, 200, 20, Component.literal(String.format("Farbs\u00e4ttigung: %.1f", Config.saturation)), Config.saturation / 2f) {
			@Override protected void updateMessage() { setMessage(Component.literal(String.format("Farbs\u00e4ttigung: %.1f", Config.saturation))); }
			@Override protected void applyValue() { Config.saturation = Math.round(value * 20) / 10f; Config.save(); }
		});
		addRenderableWidget(Button.builder(Component.literal("Tetris"), b -> minecraft.setScreen(new TetrisScreen())).bounds(x, y + 158, 98, 20).build());
		addRenderableWidget(Button.builder(Component.literal("Pong"), b -> minecraft.setScreen(new PongScreen())).bounds(x + 102, y + 158, 98, 20).build());
	}
	void add(String name, java.util.function.BooleanSupplier get, java.util.function.Consumer<Boolean> set, int x, int y) {
		addRenderableWidget(Button.builder(label(name, get.getAsBoolean()), b -> { boolean n = !get.getAsBoolean(); set.accept(n); b.setMessage(label(name, n)); Config.save(); }).bounds(x, y, 200, 20).build());
	}
	Component label(String n, boolean on) { return Component.literal(n + ": " + (on ? "AN" : "AUS")); }
	@Override public void render(GuiGraphics g, int mx, int my, float pt) {
		g.fill(0, 0, width, height, 0xAA000000);
		int px = width / 2 - 112, py = height / 4 - 40;
		g.fill(px - 1, py - 1, px + 225, py + 232, PURPLE);
		g.fill(px, py, px + 224, py + 231, PANEL);
		g.drawCenteredString(font, "LEXO CLIENT", width / 2, py + 10, PURPLE);
		super.render(g, mx, my, pt);
	}
}
