
package dev.framelen.gui;

import dev.framelen.config.ClientConfig;
import dev.framelen.theme.ThemeManager;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public final class ClickGuiScreen extends Screen {

    private static final int WHITE = 0xFFF4F1F7;
    private static final int MUTED = 0xFF96919F;

    private static final int PANEL = 0xF0121119;
    private static final int CARD = 0xCC201D28;
    private static final int CARD_HOVER = 0xDD292532;

    private static final int PANEL_WIDTH = 520;
    private static final int PANEL_HEIGHT = 310;

    private int panelX;
    private int panelY;

    private int selectedPage = 0;
    private int activeSlider = -1;

    private int primary;
    private int secondary;

    public ClickGuiScreen() {
        super(Text.literal("FrameLen Lite"));
    }

    @Override
    protected void init() {
        panelX = (width - PANEL_WIDTH) / 2;
        panelY = (height - PANEL_HEIGHT) / 2;

        updateColors();
    }

    private void updateColors() {
        primary = ThemeManager.getPrimary();
        secondary = ThemeManager.getSecondary();
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {

        // Blur is applied only once per frame.
        if (ClientConfig.blurEnabled && client != null && client.world != null) {
            applyBlur(context);
        }

        int alpha = ClientConfig.backgroundOpacity * 255 / 100;
        int background = (alpha << 24) | 0x06090F;

        context.fill(0, 0, width, height, 0x9906090F);

        // Main window
        context.fill(
                panelX, panelY,
                panelX + PANEL_WIDTH, panelY + PANEL_HEIGHT,
                PANEL
        );

        // Top gradient accent
        context.fillGradient(
                panelX, panelY,
                panelX + PANEL_WIDTH, panelY + 3,
                primary, secondary
        );

        drawHeader(context);
        drawNavigation(context, mouseX, mouseY);
        drawContent(context, mouseX, mouseY);

        // Footer
        context.fill(
                panelX, panelY + PANEL_HEIGHT - 1,
                panelX + PANEL_WIDTH, panelY + PANEL_HEIGHT,
                0x332FFFFFF
        );

        context.drawText(
                textRenderer,
                "FrameLen Lite",
                panelX + 16,
                panelY + PANEL_HEIGHT - 17,
                MUTED,
                false
        );

        context.drawText(
                textRenderer,
                "0.1.0",
                panelX + PANEL_WIDTH - 45,
                panelY + PANEL_HEIGHT - 17,
                MUTED,
                false
        );

        super.render(context, mouseX, mouseY, delta);
    }

    private void drawHeader(DrawContext context) {
        context.drawText(
                textRenderer,
                "FL",
                panelX + 17,
                panelY + 16,
                primary,
                true
        );

        context.drawText(
                textRenderer,
                "FrameLen",
                panelX + 43,
                panelY + 13,
                WHITE,
                true
        );

        context.drawText(
                textRenderer,
                "L I T E",
                panelX + 43,
                panelY + 25,
                MUTED,
                false
        );

        context.fill(
                panelX + 15,
                panelY + 48,
                panelX + PANEL_WIDTH - 15,
                panelY + 49,
                0x332FFFFFF
        );
    }

    private void drawNavigation(DrawContext context, int mouseX, int mouseY) {
        int navX = panelX + 14;
        int navY = panelY + 63;

        drawNavItem(context, mouseX, mouseY, navX, navY, "VISUALS", 0);
        drawNavItem(context, mouseX, mouseY, navX, navY + 43, "THEMES", 1);
        drawNavItem(context, mouseX, mouseY, navX, navY + 86, "SETTINGS", 2);
        drawNavItem(context, mouseX, mouseY, navX, navY + 129, "ABOUT", 3);

        context.fill(
                panelX + 126,
                panelY + 58,
                panelX + 127,
                panelY + PANEL_HEIGHT - 25,
                0x332FFFFFF
        );
    }

    private void drawNavItem(
            DrawContext context,
            int mouseX,
            int mouseY,
            int x,
            int y,
            String name,
            int page
    ) {
        boolean selected = selectedPage == page;
        boolean hovered = isInside(mouseX, mouseY, x, y, 100, 34);

        if (selected) {
            context.fill(x, y, x + 100, y + 34, 0x442FFFFFF);
            context.fill(x, y + 5, x + 3, y + 29, primary);
        } else if (hovered) {
            context.fill(x, y, x + 100, y + 34, CARD_HOVER);
        }

        context.drawText(
                textRenderer,
                name,
                x + 12,
                y + 12,
                selected ? primary : WHITE,
                selected
        );
    }

    private void drawContent(DrawContext context, int mouseX, int mouseY) {
        int x = panelX + 145;
        int y = panelY + 65;

        switch (selectedPage) {
            case 0 -> drawVisualsPage(context, x, y);
            case 1 -> drawThemesPage(context, mouseX, mouseY, x, y);
            case 2 -> drawSettingsPage(context, x, y);
            case 3 -> drawAboutPage(context, x, y);
        }
    }

    private void drawPageTitle(
            DrawContext context,
            String title,
            String subtitle,
            int x,
            int y
    ) {
        context.drawText(textRenderer, title, x, y, WHITE, true);
        context.drawText(textRenderer, subtitle, x, y + 16, MUTED, false);
    }

    private void drawVisualsPage(DrawContext context, int x, int y) {
        drawPageTitle(
                context,
                "Visuals",
                "Customize your visual experience.",
                x,
                y
        );

        drawInfoCard(
                context,
                x,
                y + 48,
                "WATERMARK",
                "FrameLen client branding"
        );

        drawInfoCard(
                context,
                x,
                y + 101,
                "INTERFACE",
                "Minimal dark interface"
        );

        drawInfoCard(
                context,
                x,
                y + 154,
                "ACCENT COLORS",
                "Dynamic theme colors"
        );
    }

    private void drawInfoCard(
            DrawContext context,
            int x,
            int y,
            String title,
            String description
    ) {
        context.fill(x, y, x + 355, y + 43, CARD);

        context.fill(x, y + 8, x + 3, y + 35, primary);

        context.drawText(
                textRenderer,
                title,
                x + 13,
                y + 9,
                WHITE,
                true
        );

        context.drawText(
                textRenderer,
                description,
                x + 13,
                y + 24,
                MUTED,
                false
        );
    }

    private void drawThemesPage(
            DrawContext context,
            int mouseX,
            int mouseY,
            int x,
            int y
    ) {
        drawPageTitle(
                context,
                "Themes",
                "Choose your favorite color combination.",
                x,
                y
        );

        drawThemeCard(
                context, mouseX, mouseY,
                x, y + 48,
                "ORANGE / RASPBERRY",
                ThemeManager.Theme.ORANGE_RASPBERRY,
                0xFFFF963D, 0xFFE74478
        );

        drawThemeCard(
                context, mouseX, mouseY,
                x, y + 99,
                "PURPLE / BLUE",
                ThemeManager.Theme.PURPLE_BLUE,
                0xFF9D4EDD, 0xFF4361EE
        );

        drawThemeCard(
                context, mouseX, mouseY,
                x, y + 150,
                "RED / BLACK",
                ThemeManager.Theme.RED_BLACK,
                0xFFFF3030, 0xFF750000
        );

        drawThemeCard(
                context, mouseX, mouseY,
                x, y + 201,
                "CYAN / BLUE",
                ThemeManager.Theme.CYAN_BLUE,
                0xFF00D9FF, 0xFF2878FF
        );
    }

    private void drawThemeCard(
            DrawContext context,
            int mouseX,
            int mouseY,
            int x,
            int y,
            String name,
            ThemeManager.Theme theme,
            int color1,
            int color2
    ) {
        boolean selected = ThemeManager.getTheme() == theme;
        boolean hovered = isInside(mouseX, mouseY, x, y, 355, 42);

        context.fill(
                x, y,
                x + 355, y + 42,
                selected ? 0xDD302B39 : hovered ? CARD_HOVER : CARD
        );

        context.fillGradient(
                x + 10, y + 10,
                x + 45, y + 32,
                color1, color2
        );

        context.drawText(
                textRenderer,
                name,
                x + 56,
                y + 16,
                selected ? WHITE : MUTED,
                selected
        );

        if (selected) {
            context.drawText(
                    textRenderer,
                    "SELECTED",
                    x + 280,
                    y + 16,
                    color1,
                    true
            );
        }
    }

    private void drawSettingsPage(DrawContext context, int x, int y) {
        drawPageTitle(
                context,
                "Settings",
                "Customize the interface appearance.",
                x,
                y
        );

        // Blur toggle
        context.fill(x, y + 43, x + 355, y + 88, CARD);

        context.drawText(
                textRenderer,
                "BACKGROUND BLUR",
                x + 12,
                y + 51,
                WHITE,
                true
        );

        context.drawText(
                textRenderer,
                ClientConfig.blurEnabled ? "ON" : "OFF",
                x + 300,
                y + 51,
                ClientConfig.blurEnabled ? primary : MUTED,
                true
        );

        drawToggle(
                context,
                x + 310,
                y + 65,
                ClientConfig.blurEnabled
        );

        drawSlider(
                context,
                x,
                y + 99,
                "BLUR STRENGTH",
                ClientConfig.blurStrength,
                20,
                String.valueOf(ClientConfig.blurStrength)
        );

        drawSlider(
                context,
                x,
                y + 161,
                "BACKGROUND OPACITY",
                ClientConfig.backgroundOpacity,
                100,
                ClientConfig.backgroundOpacity + "%"
        );
    }

    private void drawToggle(
            DrawContext context,
            int x,
            int y,
            boolean enabled
    ) {
        int color = enabled ? primary : 0xFF514D59;

        context.fill(x, y, x + 30, y + 14, color);

        int knobX = enabled ? x + 18 : x + 2;

        context.fill(
                knobX,
                y + 2,
                knobX + 10,
                y + 12,
                WHITE
        );
    }

    private void drawSlider(
            DrawContext context,
            int x,
            int y,
            String title,
            int value,
            int max,
            String display
    ) {
        context.fill(x, y, x + 355, y + 53, CARD);

        context.drawText(
                textRenderer,
                title,
                x + 12,
                y + 8,
                WHITE,
                true
        );

        context.drawText(
                textRenderer,
                display,
                x + 300,
                y + 8,
                primary,
                true
        );

        int barX = x + 13;
        int barY = y + 34;
        int barWidth = 326;

        context.fill(
                barX,
                barY,
                barX + barWidth,
                barY + 5,
                0xFF494450
        );

        int filled = max <= 0 ? 0 : barWidth * value / max;

        context.fill(
                barX,
                barY,
                barX + filled,
                barY + 5,
                primary
        );

        int knobX = barX + filled - 3;

        context.fill(
                knobX,
                barY - 3,
                knobX + 7,
                barY + 8,
                WHITE
        );
    }

    private void drawAboutPage(DrawContext context, int x, int y) {
        drawPageTitle(
                context,
                "About",
                "A lightweight Minecraft client.",
                x,
                y
        );

        context.fill(x, y + 48, x + 355, y + 105, CARD);

        context.drawText(
                textRenderer,
                "FrameLen Lite",
                x + 14,
                y + 61,
                primary,
                true
        );

        context.drawText(
                textRenderer,
                "Version 0.1.0",
                x + 14,
                y + 78,
                WHITE,
                false
        );

        context.drawText(
                textRenderer,
                "Fabric 1.21.11",
                x + 14,
                y + 91,
                MUTED,
                false
        );

        context.drawText(
                textRenderer,
                "Made for a clean and simple experience.",
                x,
                y + 125,
                MUTED,
                false
        );
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) {
            return super.mouseClicked(mouseX, mouseY, button);
        }

        int navX = panelX + 14;
        int navY = panelY + 63;

        if (isInside(mouseX, mouseY, navX, navY, 100, 34)) {
            selectedPage = 0;
            return true;
        }

        if (isInside(mouseX, mouseY, navX, navY + 43, 100, 34)) {
            selectedPage = 1;
            return true;
        }

        if (isInside(mouseX, mouseY, navX, navY + 86, 100, 34)) {
            selectedPage = 2;
            return true;
        }

        if (isInside(mouseX, mouseY, navX, navY + 129, 100, 34)) {
            selectedPage = 3;
            return true;
        }

        int x = panelX + 145;
        int y = panelY + 65;

        if (selectedPage == 1) {
            if (isInside(mouseX, mouseY, x, y + 48, 355, 42)) {
                ThemeManager.setTheme(ThemeManager.Theme.ORANGE_RASPBERRY);
                ClientConfig.save();
                updateColors();
                return true;
            }

            if (isInside(mouseX, mouseY, x, y + 99, 355, 42)) {
                ThemeManager.setTheme(ThemeManager.Theme.PURPLE_BLUE);
                ClientConfig.save();
                updateColors();
                return true;
            }

            if (isInside(mouseX, mouseY, x, y + 150, 355, 42)) {
                ThemeManager.setTheme(ThemeManager.Theme.RED_BLACK);
                ClientConfig.save();
                updateColors();
                return true;
            }

            if (isInside(mouseX, mouseY, x, y + 201, 355, 42)) {
                ThemeManager.setTheme(ThemeManager.Theme.CYAN_BLUE);
                ClientConfig.save();
                updateColors();
                return true;
            }
        }

        if (selectedPage == 2) {
            if (isInside(mouseX, mouseY, x + 290, y + 43, 55, 45)) {
                ClientConfig.blurEnabled = !ClientConfig.blurEnabled;
                ClientConfig.save();
                return true;
            }

            if (isInside(mouseX, mouseY, x + 8, y + 99, 340, 53)) {
                activeSlider = 0;
                updateSlider(mouseX, activeSlider);
                return true;
            }

            if (isInside(mouseX, mouseY, x + 8, y + 161, 340, 53)) {
                activeSlider = 1;
                updateSlider(mouseX, activeSlider);
                return true;
            }
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(
            double mouseX,
            double mouseY,
            int button,
            double deltaX,
            double deltaY
    ) {
        if (button == 0 && activeSlider != -1) {
            updateSlider(mouseX, activeSlider);
            return true;
        }

        return super.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (activeSlider != -1) {
            activeSlider = -1;
            ClientConfig.save();
            return true;
        }

        return super.mouseReleased(mouseX, mouseY, button);
    }

    private void updateSlider(double mouseX, int slider) {
        int barX = panelX + 145 + 13;
        int barWidth = 326;

        double progress = (mouseX - barX) / barWidth;
        progress = Math.max(0.0, Math.min(1.0, progress));

        if (slider == 0) {
            ClientConfig.blurStrength = (int) Math.round(progress * 20);
        } else if (slider == 1) {
            ClientConfig.backgroundOpacity = (int) Math.round(progress * 100);
        }
    }

    private boolean isInside(
            double mouseX,
            double mouseY,
            int x,
            int y,
            int width,
            int height
    ) {
        return mouseX >= x
                && mouseX <= x + width
                && mouseY >= y
                && mouseY <= y + height;
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
