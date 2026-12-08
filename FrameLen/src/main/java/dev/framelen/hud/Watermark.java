package dev.framelen.hud;

import dev.framelen.config.ClientConfig;
import dev.framelen.theme.ThemeManager;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public final class Watermark {
    private Watermark() {}

    public static void register() {
        HudRenderCallback.EVENT.register(
            (drawContext, tickCounter) -> render(drawContext)
        );
    }

    private static void render(DrawContext context) {
        MinecraftClient client = MinecraftClient.getInstance();

        if (!ClientConfig.watermarkEnabled
                || client.player == null
                || client.options.hudHidden) {
            return;
        }

        int scale = Math.max(50, Math.min(150, ClientConfig.watermarkScale));
        int height = 24 * scale / 100;

        int x = 8;
        int y = 8;

        String name = "FrameLen";
        String edition = "LITE";

        int nameWidth = client.textRenderer.getWidth(name);
        int editionWidth = client.textRenderer.getWidth(edition);

        int width = 24 + nameWidth + editionWidth + 24;

        int opacity = Math.max(
            0,
            Math.min(100, ClientConfig.watermarkOpacity)
        );

        int alpha = Math.round(opacity * 2.55f);
        int panelColor = (alpha << 24) | 0x0014111A;

        context.fill(
            x, y,
            x + width, y + height,
            panelColor
        );

        context.fillGradient(
            x, y,
            x + width / 2, y + 2,
            ThemeManager.getPrimary(),
            ThemeManager.getSecondary()
        );

        context.drawTextWithShadow(
            client.textRenderer,
            "FL",
            x + 7, y + 7,
            ThemeManager.getPrimary()
        );

        context.drawTextWithShadow(
            client.textRenderer,
            name,
            x + 27, y + 7,
            0xFFF7F2F4
        );

        context.drawTextWithShadow(
            client.textRenderer,
            edition,
            x + 30 + nameWidth, y + 7,
            ThemeManager.getPrimary()
        );
    }
}
