#!/usr/bin/env bash
set -e

APP_NAME="GuGaGram"
VERSION="1.0.0"
AUTHOR="github.com/sharagin"
DIST_DIR="dist"
STAGE_DIR="$DIST_DIR/${APP_NAME}-v${VERSION}-release"

echo "=========================================="
echo " 📦 Упаковка релиза $APP_NAME v$VERSION"
echo " 👤 Автор: $AUTHOR"
echo "=========================================="

rm -rf "$DIST_DIR"
mkdir -p "$STAGE_DIR"

# Копируем собранный APK (если есть)
if [ -d "app/build/outputs/apk/release" ]; then
    cp app/build/outputs/apk/release/*.apk "$STAGE_DIR/" 2>/dev/null || true
fi

# Копируем документацию и метаданные релиза
cp README.md "$STAGE_DIR/"

cat <<EOF > "$STAGE_DIR/RELEASE_INFO.txt"
Название мода: $APP_NAME
Версия: $VERSION
Автор: $AUTHOR
Дата сборки: $(date -u +"%Y-%m-%d %H:%M:%S UTC")

Включенные модули:
- GuGaUI Engine (Glassmorphism Blur, Animated Gradients, Custom Fonts)
- Ghost Mode (Не читать, не печатать, анти-удаление)
- AdBlock & Message Inspector (ID/DC)
EOF

# Генерация контрольных сумм SHA-256
cd "$STAGE_DIR"
sha256sum * > ../SHA256SUMS.txt
cp ../SHA256SUMS.txt .
cd - > /dev/null

# Упаковка в финальный ZIP-архив
ARCHIVE_NAME="${APP_NAME}-v${VERSION}-by-sharagin.zip"
cd "$DIST_DIR"
zip -r "$ARCHIVE_NAME" "${APP_NAME}-v${VERSION}-release"
cd - > /dev/null

echo "[✓] Архив успешно создан: $DIST_DIR/$ARCHIVE_NAME"
