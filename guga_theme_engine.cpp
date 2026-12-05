#include "guga_theme_engine.h"
#include "guga_config.h"

#include <QGraphicsDropShadowEffect>

#ifdef Q_OS_WIN
#include <windows.h>
#include <dwmapi.h>
#pragma comment(lib, "dwmapi.lib")
#endif

namespace GuGaGram {

QColor ThemeEngine::primaryAccent() {
    return QColor(0x7C, 0x4D, 0xFF);
}

QColor ThemeEngine::secondaryAccent() {
    return QColor(0x00, 0xE5, 0xFF);
}

QColor ThemeEngine::glassPanelColor(bool isDarkTheme) {
    const int alpha = qBound(120, Config::Instance().data().blurOpacity, 255);
    return isDarkTheme
        ? QColor(0x12, 0x14, 0x1C, alpha)
        : QColor(0xFF, 0xFF, 0xFF, alpha);
}

void ThemeEngine::applyWindowAcrylicEffect(QWidget* window, bool isDarkTheme) {
    if (!window || !Config::Instance().data().enableAcrylicBlur) {
        return;
    }

#ifdef Q_OS_WIN
    HWND hwnd = reinterpret_cast<HWND>(window->winId());
    if (hwnd) {
        BOOL darkMode = isDarkTheme ? TRUE : FALSE;
        DwmSetWindowAttribute(hwnd, 20, &darkMode, sizeof(darkMode));

        int backdropType = 3; // DWMSBT_TRANSIENTWINDOW (Acrylic on Windows 11)
        DwmSetWindowAttribute(hwnd, 38, &backdropType, sizeof(backdropType));
    }
#else
    Q_UNUSED(isDarkTheme);
#endif
}

void ThemeEngine::styleSidebarPanel(QWidget* panel, bool isDarkTheme) {
    if (!panel) {
        return;
    }

    const QColor bg = glassPanelColor(isDarkTheme);
    const QColor border = Config::Instance().data().neonAccents
        ? primaryAccent()
        : QColor(255, 255, 255, 45);

    panel->setStyleSheet(QString(
        "background-color: rgba(%1, %2, %3, %4);"
        "border-right: 1px solid rgba(%5, %6, %7, 90);"
        "border-radius: 12px;"
    )
    .arg(bg.red()).arg(bg.green()).arg(bg.blue()).arg(bg.alpha())
    .arg(border.red()).arg(border.green()).arg(border.blue()));
}

} // namespace GuGaGram
