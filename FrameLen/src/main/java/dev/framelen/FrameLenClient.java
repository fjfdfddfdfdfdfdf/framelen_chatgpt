package dev.framelen;

import dev.framelen.config.ClientConfig;
import dev.framelen.gui.ClickGuiScreen;
import dev.framelen.hud.Watermark;
import dev.framelen.module.ModuleManager;
import dev.framelen.theme.ThemeManager;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;

import org.lwjgl.glfw.GLFW;

public final class FrameLenClient implements ClientModInitializer {
    public static final String MOD_ID = "framelen";
    public static final String CLIENT_NAME = "FrameLen Lite";
    public static final String VERSION = "0.1.0";

    public static final ModuleManager MODULES = new ModuleManager();

    private static KeyBinding clickGuiKey;
    private static boolean initialized = false;

    @Override
    public void onInitializeClient() {
        if (initialized) return;
        initialized = true;

        ClientConfig.load();
        MODULES.registerDefaults();
        Watermark.register();

        clickGuiKey = KeyBindingHelper.registerKeyBinding(
            new KeyBinding(
                "key.framelen.clickgui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyBinding.Category.MISC
            )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (clickGuiKey.wasPressed()) {
                if (client.currentScreen instanceof ClickGuiScreen) {
                    client.setScreen(null);
                } else {
                    client.setScreen(new ClickGuiScreen());
                }
            }

            MODULES.tick(client);
        });

        System.out.println("--------------------------------");
        System.out.println("       FrameLen Lite");
        System.out.println("       Version: " + VERSION);
        System.out.println("       Client initialized!");
        System.out.println("--------------------------------");
    }

    public static MinecraftClient getMinecraft() {
        return MinecraftClient.getInstance();
    }

    public static ModuleManager getModules() {
        return MODULES;
    }

    public static String getClientName() {
        return CLIENT_NAME;
    }

    public static String getVersion() {
        return VERSION;
    }

    public static int getPrimaryColor() {
        return ThemeManager.getPrimary();
    }

    public static int getSecondaryColor() {
        return ThemeManager.getSecondary();
    }
}
