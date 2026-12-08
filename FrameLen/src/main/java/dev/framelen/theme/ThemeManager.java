
package dev.framelen.theme;

public final class ThemeManager {

    public enum Theme {
        ORANGE_RASPBERRY,
        PURPLE_BLUE,
        RED_BLACK,
        CYAN_BLUE,
        CUSTOM
    }

    private static Theme currentTheme = Theme.ORANGE_RASPBERRY;

    private static int customPrimary = 0xFFFF963D;
    private static int customSecondary = 0xFFE74478;

    private ThemeManager() {}

    public static void setTheme(Theme theme) {
        currentTheme = theme;
    }

    public static Theme getTheme() {
        return currentTheme;
    }

    public static void setCustomColors(int primary, int secondary) {
        customPrimary = primary;
        customSecondary = secondary;
    }

    public static int getPrimary() {
        return switch (currentTheme) {
            case ORANGE_RASPBERRY -> 0xFFFF963D;
            case PURPLE_BLUE -> 0xFF9D4EDD;
            case RED_BLACK -> 0xFFFF3030;
            case CYAN_BLUE -> 0xFF00D9FF;
            case CUSTOM -> customPrimary;
        };
    }

    public static int getSecondary() {
        return switch (currentTheme) {
            case ORANGE_RASPBERRY -> 0xFFE74478;
            case PURPLE_BLUE -> 0xFF4361EE;
            case RED_BLACK -> 0xFF750000;
            case CYAN_BLUE -> 0xFF2878FF;
            case CUSTOM -> customSecondary;
        };
    }
}
