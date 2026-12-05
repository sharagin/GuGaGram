$ErrorActionPreference = "Stop"

$AppName = "GuGaGram"
$Version = "1.0.0"
$Author = "github.com/sharagin"
$DistDir = "dist"
$StageDir = "$DistDir/$AppName-Desktop-v$Version-win64"

Write-Host "==========================================" -ForegroundColor Cyan
Write-Host " 📦 Упаковка $AppName Desktop v$Version (Win64)" -ForegroundColor Cyan
Write-Host " 👤 Автор: $Author" -ForegroundColor Cyan
Write-Host "==========================================" -ForegroundColor Cyan

if (Test-Path $DistDir) {
    Remove-Item -Path $DistDir -Recurse -Force
}
New-Item -ItemType Directory -Path $StageDir -Force | Out-Null

$exeFile = Get-ChildItem -Path "out" -Filter "GuGaGram.exe" -Recurse -ErrorAction SilentlyContinue | Select-Object -First 1
if (-not $exeFile) {
    $exeFile = Get-ChildItem -Path "out" -Filter "Telegram.exe" -Recurse -ErrorAction SilentlyContinue | Select-Object -First 1
}

if ($exeFile) {
    Write-Host "[+] Найден исполняемый файл: $($exeFile.FullName)" -ForegroundColor Green
    Copy-Item -Path $exeFile.FullName -Destination "$StageDir/GuGaGram.exe" -Force

    $binDir = $exeFile.DirectoryName
    Get-ChildItem -Path $binDir -Filter "*.dll" | ForEach-Object {
        Copy-Item -Path $_.FullName -Destination $StageDir -Force
    }
    if (Test-Path "$binDir/modules") {
        Copy-Item -Path "$binDir/modules" -Destination "$StageDir/modules" -Recurse -Force
    }
} else {
    Write-Error "Исполняемый файл GuGaGram.exe / Telegram.exe не найден после сборки!"
    exit 1
}

Copy-Item -Path "README.md" -Destination $StageDir -Force

$buildDate = (Get-Date).ToUniversalTime().ToString("yyyy-MM-dd HH:mm:ss UTC")
@"
Название: $AppName Desktop (Windows x64 Portable)
Версия: $Version
Автор: $Author
Дата сборки: $buildDate

Включенные модули:
- GuGaUI Desktop (Windows 10/11 Acrylic Blur, Neon Glass, скрытие Stories)
- Ghost Mode (не читать сообщения, скрытие набора текста, анти-удаление)
- AdBlock (отключение рекламы в каналах) & ID/DC Inspector
"@ | Out-File -FilePath "$StageDir/RELEASE_INFO.txt" -Encoding utf8

# Генерация SHA256SUMS.txt
$hashLines = @()
Get-ChildItem -Path $StageDir -File -Recurse | ForEach-Object {
    $hash = (Get-FileHash -Path $_.FullName -Algorithm SHA256).Hash.ToLower()
    $relPath = $_.FullName.Substring((Resolve-Path $StageDir).Path.Length + 1).Replace('', '/')
    $hashLines += "$hash  $relPath"
}
$hashLines | Out-File -FilePath "$DistDir/SHA256SUMS.txt" -Encoding utf8
Copy-Item -Path "$DistDir/SHA256SUMS.txt" -Destination "$StageDir/SHA256SUMS.txt" -Force

# Создание финального ZIP-архива
$ArchivePath = "$DistDir/$AppName-Desktop-v$Version-win64-by-sharagin.zip"
Compress-Archive -Path "$StageDir/*" -DestinationPath $ArchivePath -Force

Write-Host "[✓] Готовый архив для ПК создан: $ArchivePath" -ForegroundColor Green
