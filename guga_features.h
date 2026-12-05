#pragma once

#include <QSet>
#include <QPair>
#include <QString>
#include <cstdint>

namespace GuGaGram {

class Features {
public:
    static bool shouldSendReadReceipt();
    static bool shouldSendTypingAction();

    static bool onMessagesDeleted(int64_t peerId, const QList<int32_t>& messageIds);
    static bool isMessageMarkedDeleted(int64_t peerId, int32_t messageId);

    static bool shouldFilterSponsoredMessages();
    static QString formatInspectorInfo(int64_t chatId, int64_t senderId, int32_t msgId, int dcId);

private:
    static QSet<QPair<int64_t, int32_t>>& deletedStorage();
};

} // namespace GuGaGram
