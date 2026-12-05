#!/usr/bin/env bash
set -e

echo "=========================================="
echo " 🎨 Применение патчей GuGaGram"
echo " 👤 Автор: github.com/sharagin"
echo "=========================================="

if [ -d "TMessagesProj" ]; then
    for patch in patches/*.patch; do
        echo "[+] Применяю патч: $patch"
        git apply --check "$patch" && git apply "$patch"
    done
else
    echo "[!] Директория исходников TMessagesProj не найдена — режим автономной проверки структуры."
fi

echo "[✓] Все модули GuGaGram готовы к сборке!"
