@echo off
title Election / Voting System (Advanced Launcher)
color 0A
cls

echo =========================================
echo          ELECTION / VOTING SYSTEM
echo =========================================
echo.

echo Initializing...
ping localhost -n 2 >nul

echo Loading modules...
ping localhost -n 2 >nul

echo Checking files...
ping localhost -n 2 >nul

echo Preparing interface...
ping localhost -n 2 >nul

echo Starting system...
echo.

:: Reset back to default colors (black & white)
color 07

java Main

echo.
pause