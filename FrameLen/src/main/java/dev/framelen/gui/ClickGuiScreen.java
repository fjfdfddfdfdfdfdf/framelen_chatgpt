
package dev.framelen.gui;

import dev.framelen.config.ClientConfig;
import dev.framelen.theme.ThemeManager;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public final class ClickGuiScreen extends Screen {

    private static final int WHITE = 0xFFF8F4F6;
    private static final int MUTED = 0xFFAAA5B0;

    private static final int PANEL_WIDTH = 520;
    private static final int PANEL_HEIGHT = 310;

    private int panelX;
    private int panelY;

    private int primary;
    private int secondary;

    private int selectedPage = 0;
    private int activeSlider = -1;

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

        context.fill(0, 0, width, height, 0x9906090F);

        updateColors();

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

        int alpha = ClientConfig.backgroundOpacity * 255 / 100;
        int background = (alpha << 24) | 0x00111119;

        context.fill(panelX, panelY, right, bottom, background);

        // Subtle outer border.
        context.fill(panelX, panelY, right, panelY + 1, 0x44FFFFFF);
        context.fill(panelX, bottom - 1, right, bottom, 0x33FFFFFF);
        context.fill(panelX, panelY, panelX + 1, bottom, 0x33FFFFFF);
        context.fill(right - 1, panelY, right, bottom, 0x33FFFFFF);

        // Theme accent.
        context.fill(panelX + 1, panelY + 1,
                panelX + PANEL_WIDTH / 2, panelY + 4, primary);

        context.fill(panelX + PANEL_WIDTH / 2, panelY + 1,
                right - 1, panelY + 4, secondary);
    }

    private void drawHeader(DrawContext context) {

        context.drawText(textRenderer, "FrameLen",
                panelX + 20, panelY + 17, WHITE, true);

        context.drawText(textRenderer, "L I T E",
                panelX + 21, panelY + 32, secondary, false);

        context.drawText(textRenderer, "CLIENT INTERFACE",
                panelX + 380, panelY + 25, MUTED, false);

        context.fill(panelX + 15, panelY + 52,
                panelX + PANEL_WIDTH - 15, panelY + 53, 0x33FFFFFF);
    }

    private void drawNavigation(DrawContext context) {

        int navX = panelX + 15;
        int navY = panelY + 65;

        context.fill(navX, navY, navX + 112,
                panelY + PANEL_HEIGHT - 17, 0x991B1922);

        drawNavItem(context, "VISUALS", navX + 10, navY + 15, selectedPage == 0);
        drawNavItem(context, "THEMES", navX + 10, navY + 48, selectedPage == 1);
        drawNavItem(context, "SETTINGS", navX + 10, navY + 81, selectedPage == 2);
        drawNavItem(context, "ABOUT", navX + 10, navY + 114, selectedPage == 3);

        context.drawText(textRenderer, "FRAME LEN",
                navX + 10, panelY + PANEL_HEIGHT - 37, 0xFF77727F, false);
    }

    private void drawNavItem(
            DrawContext context,
            String name,
            int x,
            int y,
            boolean selected
    ) {

        if (selected) {
            context.fill(x - 5, y - 5, x + 96, y + 15, 0x44FFFFFF);
            context.fill(x - 5, y - 5, x - 2, y + 15, primary);
        }

        context.drawText(textRenderer, name,
                x + 5, y, selected ? WHITE : MUTED, false);
    }

    private void drawContent(DrawContext context) {

        int x = panelX + 145;
        int y = panelY + 72;

        switch (selectedPage) {
            case 0 -> drawVisualsPage(context, x, y);
            case 1 -> drawThemesPage(context, x, y);
            case 2 -> drawSettingsPage(context, x, y);
            case 3 -> drawAboutPage(context, x, y);
            default -> drawVisualsPage(context, x, y);
        }
    }

    private void drawVisualsPage(DrawContext context, int x, int y) {

        drawPageTitle(context, "Visuals",
                "Visual modules and interface elements.", x, y);

        drawInfoCard(context, x, y + 48,
                "WATERMARK", "Client name and visual branding.");

        drawInfoCard(context, x, y + 108,
                "CLICK GUI", "Interface customization.");

        drawInfoCard(context, x, y + 168,
                "VISUAL EFFECTS", "More visual features are coming soon.");
    }

    private void drawThemesPage(DrawContext context, int x, int y) {

        drawPageTitle(context, "Themes",
                "Click a palette to change the client colors.", x, y);

        drawThemeCard(context, x, y + 48,
                "ORANGE x RASPBERRY", "Default FrameLen theme.",
                0xFFFF963D, 0xFFE74478,
                ThemeManager.Theme.ORANGE_RASPBERRY);

        drawThemeCard(context, x + 180, y + 48,
                "PURPLE x BLUE", "Purple and blue.",
                0xFF9D4EDD, 0xFF4361EE,
                ThemeManager.Theme.PURPLE_BLUE);

        drawThemeCard(context, x, y + 132,
                "RED x BLACK", "Red and dark.",
                0xFFFF3030, 0xFF750000,
                ThemeManager.Theme.RED_BLACK);

        drawThemeCard(context, x + 180, y + 132,
                "CYAN x BLUE", "Cold blue palette.",
                0xFF00D9FF, 0xFF2878FF,
                ThemeManager.Theme.CYAN_BLUE);
    }

    private void drawSettingsPage(DrawContext context, int x, int y) {

        drawPageTitle(context, "Settings",
                "Customize the interface appearance.", x, y);

        // Blur toggle.
        context.fill(x, y + 43, x + 355, y + 88, 0xCC201D28);

        context.drawText(textRenderer, "BACKGROUND BLUR",
                x + 12, y + 51, WHITE, false);

        context.drawText(textRenderer,
                ClientConfig.blurEnabled ? "ON" : "OFF",
                x + 300, y + 51,
                ClientConfig.blurEnabled ? primary : MUTED, false);

        drawToggle(context, x + 310, y + 65, ClientConfig.blurEnabled);

        // Blur strength slider.
        drawSlider(
                context, x, y + 99,
                "BLUR STRENGTH",
                ClientConfig.blurStrength,
                20,
                String.valueOf(ClientConfig.blurStrength)
        );

        // Background opacity slider.
        drawSlider(
                context, x, y + 161,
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

        int color = enabled ? primary : 0xFF55515C;

        context.fill(x, y, x + 30, y + 13, color);

        int knobX = enabled ? x + 19 : x + 3;

        context.fill(
                knobX, y + 2,
                knobX + 9, y + 11,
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
            String valueText
    ) {

        context.fill(x, y, x + 355, y + 53, 0xCC201D28);

        context.drawText(
                textRenderer, title,
                x + 12, y + 8, WHITE, false
        );

        context.drawText(
                textRenderer, valueText,
                x + 300, y + 8, primary, false
        );

        int barX = x + 13;
        int barY = y + 34;
        int barWidth = 326;

        context.fill(
                barX, barY,
                barX + barWidth, barY + 5,
                0xFF494550
        );

        int filled = max <= 0 ? 0 : barWidth * value / max;

        context.fill(
                barX, barY,
                barX + filled, barY + 5,
                primary
        );

        context.fill(
                barX + filled - 3, barY - 3,
                barX + filled + 4, barY + 8,
                secondary
        );
    }

    private void drawAboutPage(DrawContext context, int x, int y) {

        drawPageTitle(context, "About",
                "Information about your client.", x, y);

        drawInfoCard(context, x, y + 48,
                "FRAME LEN LITE", "Version 0.1.0");

        drawInfoCard(context, x, y + 108,
                "DEVELOPMENT", "Custom Fabric client.");

        drawInfoCard(context, x, y + 168,
                "STATUS", "Visual foundation in development.");
    }

    private void drawPageTitle(
            DrawContext context,
            String title,
            String subtitle,
            int x,
            int y
    ) {

        context.drawText(textRenderer, title, x, y, WHITE, true);
        context.drawText(textRenderer, subtitle, x, y + 17, MUTED, false);
    }

    private void drawInfoCard(
            DrawContext context,
            int x,
            int y,
            String title,
            String description
    ) {

        context.fill(x, y, x + 355, y + 48, 0xCC201D28);
        context.fill(x, y, x + 3, y + 48, secondary);

        context.drawText(textRenderer, title,
                x + 13, y + 9, WHITE, false);

        context.drawText(textRenderer, description,
                x + 13, y + 25, MUTED, false);
    }

    private void drawThemeCard(
            DrawContext context,
            int x,
            int y,
            String title,
            String description,
            int color1,
            int color2,
            ThemeManager.Theme theme
    ) {

        boolean selected = ThemeManager.getTheme() == theme;

        context.fill(x, y, x + 170, y + 70,
                selected ? 0xEE302838 : 0xCC201D28);

        context.fill(x, y, x + 3, y + 70, color1);
        context.fill(x + 3, y, x + 6, y + 70, color2);

        context.drawText(textRenderer, title,
                x + 12, y + 13, WHITE, false);

        context.drawText(textRenderer, description,
                x + 12, y + 31, MUTED, false);

        context.fill(x + 112, y + 48, x + 128, y + 60, color1);
        context.fill(x + 128, y + 48, x + 144, y + 60, color2);

        if (selected) {
            context.drawText(textRenderer, "ACTIVE",
                    x + 12, y + 51, color1, false);
        }
    }

    private boolean isInside(
            double mouseX,
            double mouseY,
            int x,
            int y,
            int w,
            int h
    ) {
        return mouseX >= x && mouseX <= x + w
                && mouseY >= y && mouseY <= y + h;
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

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {

        if (button == 0) {

            int navX = panelX + 15;
            int navY = panelY + 65;

            if (mouseX >= navX && mouseX <= navX + 112) {

                if (mouseY >= navY + 10 && mouseY <= navY + 35) {
                    selectedPage = 0;
                    return true;
                }

                if (mouseY >= navY + 43 && mouseY <= navY + 68) {
                    selectedPage = 1;
                    return true;
                }

                if (mouseY >= navY + 76 && mouseY <= navY + 101) {
                    selectedPage = 2;
                    return true;
                }

                if (mouseY >= navY + 109 && mouseY <= navY + 134) {
                    selectedPage = 3;
                    return true;
                }
            }

            if (selectedPage == 1) {

                int x = panelX + 145;
                int y = panelY + 72;

                if (isInside(mouseX, mouseY, x, y + 48, 170, 70)) {
                    ThemeManager.setTheme(ThemeManager.Theme.ORANGE_RASPBERRY);
                    updateColors();
                    return true;
                }

                if (isInside(mouseX, mouseY, x + 180, y + 48, 170, 70)) {
                    ThemeManager.setTheme(ThemeManager.Theme.PURPLE_BLUE);
                    updateColors();
                    return true;
                }

                if (isInside(mouseX, mouseY, x, y + 132, 170, 70)) {
                    ThemeManager.setTheme(ThemeManager.Theme.RED_BLACK);
                    updateColors();
                    return true;
                }

                if (isInside(mouseX, mouseY, x + 180, y + 132, 170, 70)) {
                    ThemeManager.setTheme(ThemeManager.Theme.CYAN_BLUE);
                    updateColors();
                    return true;
                }
            }

            if (selectedPage == 2) {

                int x = panelX + 145;
                int y = panelY + 72;

                if (isInside(mouseX, mouseY, x + 300, y + 43, 45, 45)) {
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

        if (button == 0 && activeSlider != -1) {
            activeSlider = -1;
            ClientConfig.save();
            return true;
        }

        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
