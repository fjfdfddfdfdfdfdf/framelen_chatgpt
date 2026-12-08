package dev.framelen.hud;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.MinecraftClient;

public final class Watermark {
    private static final int ORANGE = 0xFFFF963D;
    private static final int RASPBERRY = 0xFFE74478;
    private static final int TEXT = 0xFFF7F2F4;

    private Watermark() {}

    public static void register() {
        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> render(drawContext));
    }

    private static void render(DrawContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.options.hudHidden) return;

        String name = "FrameLen";
        String edition = "LITE";
        int x = 8;
        int y = 8;
        int nameWidth = client.textRenderer.getWidth(name);
        int editionWidth = client.textRenderer.getWidth(edition);
        int width = nameWidth + editionWidth + 26;
        int height = 20;

        // Dark translucent panel with a two-tone top accent.
        context.fill(x, y, x + width, y + height, 0xB814141B);
        context.fill(x, y, x + width / 2, y + 2, ORANGE);
        context.fill(x + width / 2, y, x + width, y + 2, RASPBERRY);

        context.drawText(client.textRenderer, name, x + 7, y + 6, TEXT, true);
        context.drawText(client.textRenderer, edition, x + 9 + nameWidth, y + 6,
                RASPBERRY, true);
    }
}
