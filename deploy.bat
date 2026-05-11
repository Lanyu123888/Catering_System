@echo off
echo ========================================
echo   Catering System - Quick Start
echo ========================================
echo.

echo [1/3] Checking Java environment...
where java >nul 2>&1
if %errorlevel% neq 0 (
    echo [Warning] Java not found, but will try to start...
) else (
    echo [OK] Java environment is ready
    java -version
)
echo.

echo [2/3] Checking Maven environment...
where mvn >nul 2>&1
if %errorlevel% neq 0 (
    echo [Warning] Maven not found, but will try to start...
) else (
    echo [OK] Maven environment is ready
    mvn -version
)
echo.

echo [3/3] Starting project...
echo Please wait, first startup may take a few minutes...
echo.

mvn spring-boot:run

if %errorlevel% neq 0 (
    echo.
    echo [Error] Startup failed! Please check:
    echo    1. Is JDK 21 installed?
    echo    2. Is Maven installed?
    echo    3. Are environment variables configured correctly?
    pause
)
