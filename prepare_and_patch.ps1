$ErrorActionPreference = "Stop"

Write-Host "==========================================" -ForegroundColor Cyan
Write-Host " 🎨 Подготовка GuGaGram Desktop (Windows)" -ForegroundColor Cyan
Write-Host " 👤 Автор: github.com/sharagin" -ForegroundColor Cyan
Write-Host "==========================================" -ForegroundColor Cyan

if (-not (Test-Path "Telegram/SourceFiles")) {
    Write-Host "[+] Клонирование официальной базы Telegram Desktop..." -ForegroundColor Yellow
    git clone --depth 1 --recursive https://github.com/desktop-app/tdesktop.git tdesktop_base
    Copy-Item -Path "tdesktop_base/*" -Destination "." -Recurse -Force
    Remove-Item -Path "tdesktop_base" -Recurse -Force
}

$targetDir = "Telegram/SourceFiles/gugagram"
New-Item -ItemType Directory -Path $targetDir -Force | Out-Null
Copy-Item -Path "src/gugagram/*" -Destination $targetDir -Recurse -Force
Write-Host "[+] Исходный код GuGaGram интегрирован в $targetDir" -ForegroundColor Green

Get-ChildItem -Path "patches/*.patch" -ErrorAction SilentlyContinue | ForEach-Object {
    Write-Host "[+] Применяю патч: $($_.Name)" -ForegroundColor Yellow
    git apply --3way $_.FullName
    if ($LASTEXITCODE -ne 0) {
        Write-Host "[!] Патч $($_.Name) требует сверки с upstream, продолжаю..." -ForegroundColor DarkYellow
    }
}

Write-Host "[✓] Исходники и патчи готовы!" -ForegroundColor Green
