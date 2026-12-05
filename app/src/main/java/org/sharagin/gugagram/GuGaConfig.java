package org.sharagin.gugagram;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * Центральная конфигурация мода GuGaGram
 * Автор: github.com/sharagin
 */
public class GuGaConfig {

    public static final String MOD_NAME = "GuGaGram";
    public static final String AUTHOR = "github.com/sharagin";
    public static final String VERSION = "1.0.0-GuGa";

    private static SharedPreferences preferences;

    // Визуальные настройки (GuGaUI)
    public static boolean enableGlassmorphism = true;
    public static float blurRadius = 28.0f;
    public static int avatarCornerRadius = 18;
    public static boolean animatedGradientHeader = true;
    public static boolean useCustomFont = true;
    public static boolean hideStoriesBar = false;

    // Приватность и Ghost Mode
    public static boolean ghostModeRead = false;
    public static boolean ghostModeTyping = false;
    public static boolean antiDeleteMessages = true;
    public static boolean hidePhoneNumber = true;

    // Дополнительные функции
    public static boolean disableSponsoredMessages = true;
    public static boolean doubleTapTranslate = true;
    public static boolean showMessageDetailsId = true;
    public static boolean unlimitedPinnedChats = true;

    public static void init(Context context) {
        if (preferences == null) {
            preferences = context.getSharedPreferences("gugagram_config", Context.MODE_PRIVATE);
            loadConfig();
        }
    }

    public static void loadConfig() {
        if (preferences == null) return;
        enableGlassmorphism = preferences.getBoolean("enableGlassmorphism", true);
        blurRadius = preferences.getFloat("blurRadius", 28.0f);
        avatarCornerRadius = preferences.getInt("avatarCornerRadius", 18);
        animatedGradientHeader = preferences.getBoolean("animatedGradientHeader", true);
        useCustomFont = preferences.getBoolean("useCustomFont", true);
        hideStoriesBar = preferences.getBoolean("hideStoriesBar", false);

        ghostModeRead = preferences.getBoolean("ghostModeRead", false);
        ghostModeTyping = preferences.getBoolean("ghostModeTyping", false);
        antiDeleteMessages = preferences.getBoolean("antiDeleteMessages", true);
        hidePhoneNumber = preferences.getBoolean("hidePhoneNumber", true);

        disableSponsoredMessages = preferences.getBoolean("disableSponsoredMessages", true);
        doubleTapTranslate = preferences.getBoolean("doubleTapTranslate", true);
        showMessageDetailsId = preferences.getBoolean("showMessageDetailsId", true);
        unlimitedPinnedChats = preferences.getBoolean("unlimitedPinnedChats", true);
    }

    public static void toggleOption(String key, boolean value) {
        if (preferences != null) {
            preferences.edit().putBoolean(key, value).apply();
            loadConfig();
        }
    }
}
