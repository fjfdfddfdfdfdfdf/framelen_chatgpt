package dev.framelen.config;

import dev.framelen.theme.ThemeManager;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public final class ClientConfig {

    private static final Path FILE =
        FabricLoader.getInstance()
            .getConfigDir()
            .resolve("framelen.properties");

    public static boolean blurEnabled = true;
    public static int blurStrength = 10;
    public static int backgroundOpacity = 78;

    public static boolean watermarkEnabled = true;
    public static int watermarkOpacity = 90;
    public static int watermarkScale = 100;

    public static boolean animationsEnabled = true;

    public static String fontChoice = "DEFAULT";

    public static final List<String> alts = new ArrayList<>();
    public static String selectedAlt = "";

    private ClientConfig() {}

    public static void load() {
        if (!Files.exists(FILE)) {
            save();
            return;
        }

        Properties p = new Properties();

        try (var input = Files.newInputStream(FILE)) {
            p.load(input);

            blurEnabled = Boolean.parseBoolean(
                p.getProperty("blur.enabled", "true")
            );

            blurStrength = clamp(
                parseInt(p, "blur.strength", 10), 0, 20
            );

            backgroundOpacity = clamp(
                parseInt(p, "background.opacity", 78), 0, 100
            );

            watermarkEnabled = Boolean.parseBoolean(
                p.getProperty("watermark.enabled", "true")
            );

            watermarkOpacity = clamp(
                parseInt(p, "watermark.opacity", 90), 0, 100
            );

            watermarkScale = clamp(
                parseInt(p, "watermark.scale", 100), 50, 150
            );

            animationsEnabled = Boolean.parseBoolean(
                p.getProperty("animations.enabled", "true")
            );

            fontChoice = p.getProperty("font.choice", "DEFAULT");

            try {
                ThemeManager.setTheme(
                    ThemeManager.Theme.valueOf(
                        p.getProperty(
                            "theme.selected",
                            "BLACK_RASPBERRY"
                        )
                    )
                );
            } catch (IllegalArgumentException ignored) {
                ThemeManager.setTheme(
                    ThemeManager.Theme.BLACK_RASPBERRY
                );
            }

            alts.clear();

            String rawAlts = p.getProperty("alts", "");

            if (!rawAlts.isBlank()) {
                for (String name : rawAlts.split(",")) {
                    String clean = name.trim();

                    if (isValidNickname(clean) && !alts.contains(clean)) {
                        alts.add(clean);
                    }
                }
            }

            selectedAlt = p.getProperty("alts.selected", "");

            if (!alts.contains(selectedAlt)) {
                selectedAlt = "";
            }

        } catch (Exception e) {
            System.err.println(
                "[FrameLen] Config load error: " + e.getMessage()
            );
        }
    }

    public static void save() {
        Properties p = new Properties();

        p.setProperty("blur.enabled", String.valueOf(blurEnabled));
        p.setProperty("blur.strength", String.valueOf(blurStrength));
        p.setProperty("background.opacity", String.valueOf(backgroundOpacity));

        p.setProperty("theme.selected", ThemeManager.getTheme().name());

        p.setProperty("watermark.enabled", String.valueOf(watermarkEnabled));
        p.setProperty("watermark.opacity", String.valueOf(watermarkOpacity));
        p.setProperty("watermark.scale", String.valueOf(watermarkScale));

        p.setProperty("animations.enabled", String.valueOf(animationsEnabled));
        p.setProperty("font.choice", fontChoice);

        p.setProperty("alts", String.join(",", alts));
        p.setProperty("alts.selected", selectedAlt);

        try {
            Files.createDirectories(FILE.getParent());

            try (var output = Files.newOutputStream(FILE)) {
                p.store(output, "FrameLen Lite Settings");
            }

        } catch (IOException e) {
            System.err.println(
                "[FrameLen] Config save error: " + e.getMessage()
            );
        }
    }

    public static boolean addAlt(String nickname) {
        if (!isValidNickname(nickname) || alts.contains(nickname)) {
            return false;
        }

        alts.add(nickname);

        if (selectedAlt.isEmpty()) {
            selectedAlt = nickname;
        }

        save();
        return true;
    }

    public static void removeAlt(String nickname) {
        alts.remove(nickname);

        if (selectedAlt.equals(nickname)) {
            selectedAlt = alts.isEmpty() ? "" : alts.get(0);
        }

        save();
    }

    public static boolean isValidNickname(String nickname) {
        return nickname != null
            && nickname.matches("[A-Za-z0-9_]{3,16}");
    }

    private static int parseInt(
        Properties p,
        String key,
        int fallback
    ) {
        try {
            return Integer.parseInt(
                p.getProperty(key, String.valueOf(fallback))
            );
        } catch (NumberFormatException ignored) {
            return fallback;
        }
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }
}
