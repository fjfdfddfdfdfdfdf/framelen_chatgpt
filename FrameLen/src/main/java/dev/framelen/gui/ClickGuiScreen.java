package dev.framelen.gui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public final class ClickGuiScreen extends Screen {
    private static final int ORANGE = 0xFFFF963D;
    private static final int RASPBERRY = 0xFFE74478;
    private static final int MUTED = 0xFFAAA5B0;
    private int panelX;
    private int panelY;

    public ClickGuiScreen() {
        super(Text.literal("FrameLen"));
    }

    @Override
    protected void init() {
        panelX = (width - 300) / 2;
        panelY = (height - 190) / 2;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);

        int right = panelX + 300;
        int bottom = panelY + 190;

        // Main panel and orange-to-raspberry header accent.
        context.fill(panelX, panelY, right, bottom, 0xF016151C);
        context.fill(panelX, panelY, right, panelY + 3, ORANGE);
        context.fill(panelX + 150, panelY, right, panelY + 3, RASPBERRY);

        context.drawText(textRenderer, "FrameLen", panelX + 15, panelY + 14,
                0xFFF8F4F6, true);
        context.drawText(textRenderer, "L I T E", panelX + 15, panelY + 30,
                RASPBERRY, false);

        // Left navigation rail.
        context.fill(panelX + 12, panelY + 53, panelX + 88, bottom - 14, 0xFF211D27);
        context.fill(panelX + 12, panelY + 53, panelX + 14, panelY + 79, ORANGE);
        context.drawText(textRenderer, "VISUALS", panelX + 23, panelY + 62,
                0xFFFFB36D, false);
        context.drawText(textRenderer, "ABOUT", panelX + 23, panelY + 91,
                MUTED, false);

        // Main content area.
        context.drawText(textRenderer, "Welcome to FrameLen", panelX + 105,
                panelY + 61, 0xFFF8F4F6, false);
        context.drawText(textRenderer, "Your client, your style.", panelX + 105,
                panelY + 77, MUTED, false);

        context.fill(panelX + 104, panelY + 103, right - 14, panelY + 151, 0xFF211D27);
        context.fill(panelX + 104, panelY + 103, panelX + 107, panelY + 151, RASPBERRY);
        context.drawText(textRenderer, "Modules are coming soon", panelX + 116,
                panelY + 114, 0xFFF8F4F6, false);
        context.drawText(textRenderer, "For now, enjoy the visual preview.",
                panelX + 116, panelY + 130, MUTED, false);

        context.drawText(textRenderer, "RIGHT SHIFT  •  CLOSE",
                panelX + 15, bottom - 25, MUTED, false);

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
