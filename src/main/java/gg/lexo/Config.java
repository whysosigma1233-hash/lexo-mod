package gg.lexo;
import java.nio.file.*;
import java.util.Properties;
public class Config {
	public static boolean showFps = true, showCoords = true, showKeystrokes = true, showCps = true;
	public static boolean fullbright = false, zooming = false, localCape = false;
	public static float saturation = 1.0f; // 0.0 (schwarz-weiss) bis 2.0 (sehr bunt), Schritte 0.1
	static final Path FILE = Paths.get("config", "lexoclient.properties");
	public static void load() {
		try {
			if (!Files.exists(FILE)) return;
			Properties p = new Properties(); p.load(Files.newBufferedReader(FILE));
			showFps = b(p, "fps", true); showCps = b(p, "cps", true); showCoords = b(p, "coords", true);
			showKeystrokes = b(p, "keys", true); fullbright = b(p, "fullbright", false); localCape = b(p, "cape", false);
			saturation = Float.parseFloat(p.getProperty("saturation", "1.0"));
		} catch (Exception ignored) {}
	}
	public static void save() {
		try {
			Files.createDirectories(FILE.getParent());
			Properties p = new Properties();
			p.setProperty("fps", "" + showFps); p.setProperty("cps", "" + showCps); p.setProperty("coords", "" + showCoords);
			p.setProperty("keys", "" + showKeystrokes); p.setProperty("fullbright", "" + fullbright); p.setProperty("cape", "" + localCape);
			p.setProperty("saturation", "" + saturation);
			p.store(Files.newBufferedWriter(FILE), "LEXO Client");
		} catch (Exception ignored) {}
	}
	static boolean b(Properties p, String k, boolean d) { return Boolean.parseBoolean(p.getProperty(k, "" + d)); }
}
