package gg.lexo.games;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

public class TetrisScreen extends Screen {
	static final int C = 10, R = 20, S = 10;
	static final int[][][] SHAPES = {
		{{0,0},{1,0},{2,0},{3,0}}, {{0,0},{1,0},{0,1},{1,1}}, {{0,0},{1,0},{2,0},{1,1}},
		{{0,0},{1,0},{2,0},{0,1}}, {{0,0},{1,0},{2,0},{2,1}}, {{1,0},{2,0},{0,1},{1,1}}, {{0,0},{1,0},{1,1},{2,1}}};
	static final int[] COL = {0xFF00FFFF, 0xFFFFFF00, 0xFFAA00FF, 0xFFFF8800, 0xFF0000FF, 0xFF00FF00, 0xFFFF0000};
	int[][] grid = new int[R][C];
	int[][] cur; int type, px, py, score, t; boolean over;
	public TetrisScreen() { super(Component.literal("Tetris")); spawn(); }
	void spawn() {
		type = (int) (Math.random() * 7);
		cur = new int[4][]; for (int i = 0; i < 4; i++) cur[i] = SHAPES[type][i].clone();
		px = 3; py = 0; if (!fits(cur, px, py)) over = true;
	}
	boolean fits(int[][] s, int x, int y) {
		for (int[] c : s) { int gx = x + c[0], gy = y + c[1]; if (gx < 0 || gx >= C || gy >= R || (gy >= 0 && grid[gy][gx] != 0)) return false; }
		return true;
	}
	void rotate() {
		if (type == 1) return;
		int[][] n = new int[4][2]; for (int i = 0; i < 4; i++) { n[i][0] = -cur[i][1] + 1; n[i][1] = cur[i][0]; }
		if (fits(n, px, py)) cur = n;
	}
	void lock() {
		for (int[] c : cur) grid[py + c[1]][px + c[0]] = type + 1;
		int cleared = 0;
		for (int r = R - 1; r >= 0; r--) {
			boolean full = true; for (int x = 0; x < C; x++) if (grid[r][x] == 0) full = false;
			if (full) { for (int k = r; k > 0; k--) grid[k] = grid[k - 1].clone(); grid[0] = new int[C]; cleared++; r++; }
		}
		score += new int[]{0, 100, 300, 500, 800}[cleared];
		spawn();
	}
	void drop() { if (fits(cur, px, py + 1)) py++; else lock(); }
	@Override public void tick() { if (over) return; if (++t >= 12) { t = 0; drop(); } }
	@Override public boolean keyPressed(net.minecraft.client.input.KeyEvent e) {
		if (!over) switch (e.key()) {
			case GLFW.GLFW_KEY_LEFT, GLFW.GLFW_KEY_A -> { if (fits(cur, px - 1, py)) px--; }
			case GLFW.GLFW_KEY_RIGHT, GLFW.GLFW_KEY_D -> { if (fits(cur, px + 1, py)) px++; }
			case GLFW.GLFW_KEY_DOWN, GLFW.GLFW_KEY_S -> drop();
			case GLFW.GLFW_KEY_UP, GLFW.GLFW_KEY_W -> rotate();
			case GLFW.GLFW_KEY_SPACE -> { while (fits(cur, px, py + 1)) py++; lock(); }
			default -> {}
		}
		return super.keyPressed(e);
	}
	@Override public void render(GuiGraphics g, int mx, int my, float pt) {
		super.render(g, mx, my, pt);
		int ox = (width - C * S) / 2, oy = (height - R * S) / 2;
		g.fill(ox - 1, oy - 1, ox + C * S + 1, oy + R * S + 1, 0xFF444444);
		g.fill(ox, oy, ox + C * S, oy + R * S, 0xFF000000);
		for (int y = 0; y < R; y++) for (int x = 0; x < C; x++) if (grid[y][x] != 0) g.fill(ox + x * S, oy + y * S, ox + x * S + S - 1, oy + y * S + S - 1, COL[grid[y][x] - 1]);
		if (!over) for (int[] c : cur) g.fill(ox + (px + c[0]) * S, oy + (py + c[1]) * S, ox + (px + c[0]) * S + S - 1, oy + (py + c[1]) * S + S - 1, COL[type]);
		g.drawCenteredString(font, "Score: " + score + (over ? "  GAME OVER" : ""), width / 2, oy - 12, 0xFFFFFFFF);
	}
}
