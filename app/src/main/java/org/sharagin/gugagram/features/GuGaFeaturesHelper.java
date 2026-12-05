package org.sharagin.gugagram.features;

import org.sharagin.gugagram.GuGaConfig;
import java.util.HashSet;
import java.util.Set;

/**
 * Дополнительные функции GuGaGram:
 * - Ghost Mode (чтение и набор текста)
 * - Анти-удаление сообщений
 * - Блокировка рекламы
 * Автор: github.com/sharagin
 */
public class GuGaFeaturesHelper {

    private static final Set<Long> deletedMessageIds = new HashSet<>();

    /**
     * Перехват отправки статуса прочтения сообщений
     */
    public static boolean shouldSendReadReceipt() {
        return !GuGaConfig.ghostModeRead;
    }

    /**
     * Перехват отправки статуса "печатает..."
     */
    public static boolean shouldSendTypingAction() {
        return !GuGaConfig.ghostModeTyping;
    }

    /**
     * Обработка входящего пакета удаления сообщений (TL_updateDeleteMessages)
     */
    public static boolean onMessagesDeleted(long dialogId, int[] messageIds) {
        if (!GuGaConfig.antiDeleteMessages) {
            return false; // Разрешаем стандартное удаление
        }
        for (int msgId : messageIds) {
            long uniqueKey = (dialogId << 32) | (msgId & 0xFFFFFFFFL);
            deletedMessageIds.add(uniqueKey);
        }
        // Отменяем удаление из локальной БД и помечаем сообщение иконкой корзины
        return true;
    }

    public static boolean isMessageMarkedDeleted(long dialogId, int messageId) {
        long uniqueKey = (dialogId << 32) | (messageId & 0xFFFFFFFFL);
        return deletedMessageIds.contains(uniqueKey);
    }

    /**
     * Фильтрация спонсируемых сообщений (рекламы в каналах)
     */
    public static boolean shouldFilterSponsoredMessages() {
        return GuGaConfig.disableSponsoredMessages;
    }

    /**
     * Форматирование технической карточки сообщения (ID, DC, автор мода)
     */
    public static String formatMessageDebugInfo(long chatId, long senderId, int msgId, int dcId) {
        return "GuGaGram Inspector (" + GuGaConfig.AUTHOR + ")\n" +
               "• Chat ID: " + chatId + "\n" +
               "• Sender ID: " + senderId + "\n" +
               "• Message ID: " + msgId + "\n" +
               "• Datacenter: DC" + dcId;
    }
}
