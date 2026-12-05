#include "guga_features.h"
#include "guga_config.h"

namespace GuGaGram {

QSet<QPair<int64_t, int32_t>>& Features::deletedStorage() {
    static QSet<QPair<int64_t, int32_t>> storage;
    return storage;
}

bool Features::shouldSendReadReceipt() {
    return !Config::Instance().data().ghostModeRead;
}

bool Features::shouldSendTypingAction() {
    return !Config::Instance().data().ghostModeTyping;
}

bool Features::onMessagesDeleted(int64_t peerId, const QList<int32_t>& messageIds) {
    if (!Config::Instance().data().antiDeleteMessages) {
        return false;
    }
    auto& storage = deletedStorage();
    for (int32_t msgId : messageIds) {
        storage.insert(qMakePair(peerId, msgId));
    }
    return true;
}

bool Features::isMessageMarkedDeleted(int64_t peerId, int32_t messageId) {
    return deletedStorage().contains(qMakePair(peerId, messageId));
}

bool Features::shouldFilterSponsoredMessages() {
    return Config::Instance().data().disableSponsoredMessages;
}

QString Features::formatInspectorInfo(int64_t chatId, int64_t senderId, int32_t msgId, int dcId) {
    return QString(
        "GuGaGram Desktop Inspector (%1)
"
        "• Chat ID: %2
"
        "• Sender ID: %3
"
        "• Message ID: %4
"
        "• Datacenter: DC%5"
    )
    .arg(Config::kAuthor)
    .arg(chatId)
    .arg(senderId)
    .arg(msgId)
    .arg(dcId);
}

} // namespace GuGaGram
