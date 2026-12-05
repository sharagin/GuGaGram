#pragma once

#include <QColor>
#include <QWidget>

namespace GuGaGram {

class ThemeEngine {
public:
    static QColor primaryAccent();
    static QColor secondaryAccent();
    static QColor glassPanelColor(bool isDarkTheme);

    static void applyWindowAcrylicEffect(QWidget* window, bool isDarkTheme);
    static void styleSidebarPanel(QWidget* panel, bool isDarkTheme);
};

} // namespace GuGaGram
