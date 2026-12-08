package dev.framelen.gui;

import dev.framelen.config.ClientConfig;
import dev.framelen.theme.ThemeManager;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public final class ClickGuiScreen extends Screen {

    private static final int WHITE = 0xFFF8F4F6;
    private static final int MUTED = 0xFFAAA5B0;

    private int panelX;
    private int panelY;

    private int primary;
    private int secondary;

    private static final int PANEL_WIDTH = 520;
    private static final int PANEL_HEIGHT = 310;

    public ClickGuiScreen() {
        super(Text.literal("FrameLen Lite"));
    }

    @Override
    protected void init() {
        panelX = (width - PANEL_WIDTH) / 2;
        panelY = (height - PANEL_HEIGHT) / 2;

        primary = ThemeManager.getPrimary();
        secondary = ThemeManager.getSecondary();
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {

        // Dark overlay instead of renderBackground().
        // This avoids triggering Minecraft's blur twice.
        context.fill(0, 0, width, height, 0x9906090F);

        drawMainPanel(context);
        drawHeader(context);
        drawNavigation(context);
        drawContent(context);
        drawFooter(context);

        super.render(context, mouseX, mouseY, delta);
    }

    private void drawMainPanel(DrawContext context) {

        int right = panelX + PANEL_WIDTH;
        int bottom = panelY + PANEL_HEIGHT;

        // Main glass-style background.
        context.fill(
                panelX,
                panelY,
                right,
                bottom,
                0xEE111119
        );

        // Subtle outer border.
        context.fill(panelX, panelY, right, panelY + 1, 0x44FFFFFF);
        context.fill(panelX, bottom - 1, right, bottom, 0x332FFFFFF);
        context.fill(panelX, panelY, panelX + 1, bottom, 0x33FFFFFF);
        context.fill(right - 1, panelY, right, bottom, 0x33FFFFFF);

        // Gradient-like accent line.
        context.fill(
                panelX + 1,
                panelY + 1,
                panelX + PANEL_WIDTH / 2,
                panelY + 4,
                primary
        );

        context.fill(
                panelX + PANEL_WIDTH / 2,
                panelY + 1,
                right - 1,
                panelY + 4,
                secondary
        );
    }

    private void drawHeader(DrawContext context) {

        context.drawText(
                textRenderer,
                "FrameLen",
                panelX + 20,
                panelY + 17,
                WHITE,
                true
        );

        context.drawText(
                textRenderer,
                "L I T E",
                panelX + 21,
                panelY + 32,
                secondary,
                false
        );

        context.drawText(
                textRenderer,
                "CLIENT INTERFACE",
                panelX + 380,
                panelY + 25,
                MUTED,
                false
        );

        context.fill(
                panelX + 15,
                panelY + 52,
                panelX + PANEL_WIDTH - 15,
                panelY + 53,
                0x33FFFFFF
        );
    }

    private void drawNavigation(DrawContext context) {

        int navX = panelX + 15;
        int navY = panelY + 65;

        // Navigation background.
        context.fill(
                navX,
                navY,
                navX + 112,
                panelY + PANEL_HEIGHT - 17,
                0x991B1922
        );

        drawNavItem(context, "VISUALS", navX + 10, navY + 15, true);
        drawNavItem(context, "THEMES", navX + 10, navY + 48, false);
        drawNavItem(context, "SETTINGS", navX + 10, navY + 81, false);
        drawNavItem(context, "ABOUT", navX + 10, navY + 114, false);

        context.drawText(
                textRenderer,
                "FRAME LEN",
                navX + 10,
                panelY + PANEL_HEIGHT - 37,
                0xFF77727F,
                false
        );
    }

    private void drawNavItem(
            DrawContext context,
            String name,
            int x,
            int y,
            boolean selected
    ) {

        if (selected) {
            context.fill(
                    x - 5,
                    y - 5,
                    x + 96,
                    y + 15,
                    0x443FFFFFF
            );

            context.fill(
                    x - 5,
                    y - 5,
                    x - 2,
                    y + 15,
                    primary
            );
        }

        context.drawText(
                textRenderer,
                name,
                x + 5,
                y,
                selected ? WHITE : MUTED,
                false
        );
    }

    private void drawContent(DrawContext context) {

        int contentX = panelX + 145;
        int contentY = panelY + 72;

        context.drawText(
                textRenderer,
                "Welcome to FrameLen",
                contentX,
                contentY,
                WHITE,
                true
        );

        context.drawText(
                textRenderer,
                "Customize your visual experience.",
                contentX,
                contentY + 17,
                MUTED,
                false
        );

        drawInfoCard(
                context,
                contentX,
                contentY + 48,
                "VISUAL MODULES",
                "Your visual modules will appear here."
        );

        drawInfoCard(
                context,
                contentX,
                contentY + 108,
                "CLIENT THEME",
                "Orange x Raspberry"
        );

        drawInfoCard(
                context,
                contentX,
                contentY + 168,
                "INTERFACE",
                "FrameLen Lite  |  Version 0.1.0"
        );
    }

    private void drawInfoCard(
            DrawContext context,
            int x,
            int y,
            String title,
            String description
    ) {

        int cardWidth = 355;
        int cardHeight = 48;

        context.fill(
                x,
                y,
                x + cardWidth,
                y + cardHeight,
                0xCC201D28
        );

        context.fill(
                x,
                y,
                x + 3,
                y + cardHeight,
                secondary
        );

        context.drawText(
                textRenderer,
                title,
                x + 13,
                y + 9,
                WHITE,
                false
        );

        context.drawText(
                textRenderer,
                description,
                x + 13,
                y + 25,
                MUTED,
                false
        );
    }

    private void drawFooter(DrawContext context) {

        context.drawText(
                textRenderer,
                "RIGHT SHIFT  -  CLOSE",
                panelX + 18,
                panelY + PANEL_HEIGHT - 25,
                MUTED,
                false
        );

        context.drawText(
                textRenderer,
                "FRAME LEN LITE",
                panelX + PANEL_WIDTH - 112,
                panelY + PANEL_HEIGHT - 25,
                secondary,
                false
        );
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
