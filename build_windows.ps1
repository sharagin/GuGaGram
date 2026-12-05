param(
    [string]$Configuration = "Release"
)

$ErrorActionPreference = "Stop"

Write-Host "==========================================" -ForegroundColor Cyan
Write-Host " 🛠️ Сборка GuGaGram.exe ($Configuration)" -ForegroundColor Cyan
Write-Host " 👤 Автор: github.com/sharagin" -ForegroundColor Cyan
Write-Host "==========================================" -ForegroundColor Cyan

if (Test-Path "Telegram/configure.bat") {
    Push-Location "Telegram"
    cmd.exe /c "configure.bat -D TDESKTOP_API_ID=2040 -D TDESKTOP_API_HASH=b18441a1ff607e10a989891a5462e627"
    Pop-Location

    cmake --build out --config $Configuration --target Telegram --parallel
} else {
    Write-Host "[!] configure.bat не найден, проверяю наличие CMakeLists.txt..." -ForegroundColor Yellow
    cmake -B out/build -G Ninja -DCMAKE_BUILD_TYPE=$Configuration
    cmake --build out/build --parallel
}

# Переименовываем выходной бинарник в GuGaGram.exe
$exeCandidate = Get-ChildItem -Path "out" -Filter "Telegram.exe" -Recurse -ErrorAction SilentlyContinue | Select-Object -First 1
if ($exeCandidate) {
    $targetExe = Join-Path $exeCandidate.DirectoryName "GuGaGram.exe"
    Copy-Item -Path $exeCandidate.FullName -Destination $targetExe -Force
    Write-Host "[✓] Собран бинарник: $targetExe" -ForegroundColor Green
}
