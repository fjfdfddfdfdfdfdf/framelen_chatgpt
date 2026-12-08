
package dev.framelen.config;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class ClientConfig {

    private static final Path FILE =
            FabricLoader.getInstance().getConfigDir()
                    .resolve("framelen.properties");

    public static boolean blurEnabled = true;
    public static int blurStrength = 10;
    public static int backgroundOpacity = 75;

    private ClientConfig() {}

    public static void load() {
        Properties properties = new Properties();

        if (!Files.exists(FILE)) {
            save();
            return;
        }

        try (var input = Files.newInputStream(FILE)) {
            properties.load(input);

            blurEnabled = Boolean.parseBoolean(
                    properties.getProperty("blur.enabled", "true"));

            blurStrength = clamp(
                    Integer.parseInt(properties.getProperty("blur.strength", "10")),
                    0, 20);

            backgroundOpacity = clamp(
                    Integer.parseInt(properties.getProperty("background.opacity", "75")),
                    0, 100);

        } catch (Exception e) {
            System.err.println("[FrameLen] Config load error: " + e.getMessage());
        }
    }

    public static void save() {
        Properties properties = new Properties();

        properties.setProperty("blur.enabled", String.valueOf(blurEnabled));
        properties.setProperty("blur.strength", String.valueOf(blurStrength));
        properties.setProperty("background.opacity", String.valueOf(backgroundOpacity));

        try {
            Files.createDirectories(FILE.getParent());

            try (var output = Files.newOutputStream(FILE)) {
                properties.store(output, "FrameLen Lite Settings");
            }
        } catch (IOException e) {
            System.err.println("[FrameLen] Config save error: " + e.getMessage());
        }
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }
}
