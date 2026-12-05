#include "guga_config.h"

#include <QDir>
#include <QFile>
#include <QJsonDocument>
#include <QStandardPaths>

namespace GuGaGram {

Config& Config::Instance() {
    static Config instance;
    return instance;
}

void Config::load(const QString& configPath) {
    if (!configPath.isEmpty()) {
        _filePath = configPath;
    } else if (_filePath.isEmpty()) {
        const QString baseDir = QStandardPaths::writableLocation(QStandardPaths::AppDataLocation);
        QDir().mkpath(baseDir);
        _filePath = baseDir + "/gugagram_config.json";
    }

    QFile file(_filePath);
    if (!file.exists() || !file.open(QIODevice::ReadOnly)) {
        save();
        return;
    }

    const QJsonDocument doc = QJsonDocument::fromJson(file.readAll());
    file.close();
    if (!doc.isObject()) {
        return;
    }

    const QJsonObject obj = doc.object();
    _data.enableAcrylicBlur = obj.value("enableAcrylicBlur").toBool(true);
    _data.blurOpacity = obj.value("blurOpacity").toInt(215);
    _data.avatarCornerRadius = obj.value("avatarCornerRadius").toInt(14);
    _data.neonAccents = obj.value("neonAccents").toBool(true);
    _data.hideStoriesBar = obj.value("hideStoriesBar").toBool(false);

    _data.ghostModeRead = obj.value("ghostModeRead").toBool(false);
    _data.ghostModeTyping = obj.value("ghostModeTyping").toBool(false);
    _data.antiDeleteMessages = obj.value("antiDeleteMessages").toBool(true);

    _data.disableSponsoredMessages = obj.value("disableSponsoredMessages").toBool(true);
    _data.showMessageDetailsId = obj.value("showMessageDetailsId").toBool(true);
    _data.doubleTapTranslate = obj.value("doubleTapTranslate").toBool(true);
}

void Config::save() const {
    if (_filePath.isEmpty()) {
        return;
    }

    QJsonObject obj;
    obj["modName"] = kModName;
    obj["author"] = kAuthor;
    obj["version"] = kVersion;

    obj["enableAcrylicBlur"] = _data.enableAcrylicBlur;
    obj["blurOpacity"] = _data.blurOpacity;
    obj["avatarCornerRadius"] = _data.avatarCornerRadius;
    obj["neonAccents"] = _data.neonAccents;
    obj["hideStoriesBar"] = _data.hideStoriesBar;

    obj["ghostModeRead"] = _data.ghostModeRead;
    obj["ghostModeTyping"] = _data.ghostModeTyping;
    obj["antiDeleteMessages"] = _data.antiDeleteMessages;

    obj["disableSponsoredMessages"] = _data.disableSponsoredMessages;
    obj["showMessageDetailsId"] = _data.showMessageDetailsId;
    obj["doubleTapTranslate"] = _data.doubleTapTranslate;

    QFile file(_filePath);
    if (file.open(QIODevice::WriteOnly)) {
        file.write(QJsonDocument(obj).toJson(QJsonDocument::Indented));
        file.close();
    }
}

} // namespace GuGaGram
