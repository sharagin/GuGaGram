#pragma once

#include <QString>
#include <QJsonObject>

namespace GuGaGram {

struct ConfigData {
    bool enableAcrylicBlur = true;
    int blurOpacity = 215;
    int avatarCornerRadius = 14;
    bool neonAccents = true;
    bool hideStoriesBar = false;

    bool ghostModeRead = false;
    bool ghostModeTyping = false;
    bool antiDeleteMessages = true;

    bool disableSponsoredMessages = true;
    bool showMessageDetailsId = true;
    bool doubleTapTranslate = true;
};

class Config {
public:
    static constexpr const char* kModName = "GuGaGram Desktop";
    static constexpr const char* kAuthor = "github.com/sharagin";
    static constexpr const char* kVersion = "1.0.0";

    static Config& Instance();

    void load(const QString& configPath = QString());
    void save() const;

    ConfigData& data() { return _data; }
    const ConfigData& data() const { return _data; }

private:
    Config() = default;
    QString _filePath;
    ConfigData _data;
};

} // namespace GuGaGram
