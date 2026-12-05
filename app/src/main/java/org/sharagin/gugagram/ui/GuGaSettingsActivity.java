package org.sharagin.gugagram.ui;

import java.util.ArrayList;
import java.util.List;
import org.sharagin.gugagram.GuGaConfig;

/**
 * Экран настроек мода GuGaGram (интегрируется в стандартное меню настроек Telegram)
 * Автор: github.com/sharagin
 */
public class GuGaSettingsActivity {

    public static class SettingItem {
        public final String title;
        public final String subtitle;
        public final String configKey;
        public final boolean enabled;

        public SettingItem(String title, String subtitle, String configKey, boolean enabled) {
            this.title = title;
            this.subtitle = subtitle;
            this.configKey = configKey;
            this.enabled = enabled;
        }
    }

    public static List<SettingItem> getSettingsList() {
        List<SettingItem> items = new ArrayList<>();

        // Секция: Визуал (GuGaUI)
        items.add(new SettingItem(
                "Glassmorphism & Размытие",
                "Полупрозрачные панели и шапка чата с эффектом размытия",
                "enableGlassmorphism",
                GuGaConfig.enableGlassmorphism
        ));
        items.add(new SettingItem(
                "Анимированный градиент",
                "Плавная неоновая подсветка профиля и плавающих кнопок",
                "animatedGradientHeader",
                GuGaConfig.animatedGradientHeader
        ));
        items.add(new SettingItem(
                "Скрыть панель историй",
                "Компактный вид списка чатов без верхних кружков Stories",
                "hideStoriesBar",
                GuGaConfig.hideStoriesBar
        ));

        // Секция: Приватность (Ghost Mode)
        items.add(new SettingItem(
                "Не читать сообщения (Ghost Read)",
                "Собеседник не увидит две галочки прочтения",
                "ghostModeRead",
                GuGaConfig.ghostModeRead
        ));
        items.add(new SettingItem(
                "Скрыть набор текста",
                "Не отправлять статус «печатает...» и запись голосового",
                "ghostModeTyping",
                GuGaConfig.ghostModeTyping
        ));
        items.add(new SettingItem(
                "Анти-удаление сообщений",
                "Сохранять удаленные сообщения в чате с меткой",
                "antiDeleteMessages",
                GuGaConfig.antiDeleteMessages
        ));

        // Секция: Дополнительно
        items.add(new SettingItem(
                "Отключить рекламу в каналах",
                "Скрывать спонсируемые посты Telegram",
                "disableSponsoredMessages",
                GuGaConfig.disableSponsoredMessages
        ));
        items.add(new SettingItem(
                "Детали сообщения (ID / DC)",
                "Показывать ID пользователя и датацентр в контекстном меню",
                "showMessageDetailsId",
                GuGaConfig.showMessageDetailsId
        ));

        return items;
    }

    public static String getAboutFooter() {
        return GuGaConfig.MOD_NAME + " v" + GuGaConfig.VERSION + " • Автор: " + GuGaConfig.AUTHOR;
    }
}
