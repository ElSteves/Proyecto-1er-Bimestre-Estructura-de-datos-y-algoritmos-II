@echo off
REM Script de compilación y ejecución con JavaFX para Windows

echo ========================================
echo Compilador JavaFX - EDA2 Proyecto
echo ========================================

REM Configurar la ruta de JavaFX
REM Descarga JavaFX SDK desde: https://gluonhq.com/products/javafx/
REM Y extrae en C:\javafx-sdk-21 (o ajusta esta ruta)
set JAVAFX_PATH=C:\javafx-sdk-21
set JAVAFX_LIB=%JAVAFX_PATH%\lib

REM Verificar si la carpeta bin existe, si no, crearla
if not exist bin mkdir bin

echo.
echo [1] Verificando JavaFX en: %JAVAFX_PATH%
if not exist "%JAVAFX_LIB%" (
    echo.
    echo ERROR: No se encontró JavaFX en %JAVAFX_PATH%
    echo.
    echo Solución:
    echo 1. Descarga JavaFX SDK desde: https://gluonhq.com/products/javafx/
    echo 2. Extrae el archivo en C:\javafx-sdk-21
    echo 3. Ejecuta este script nuevamente
    echo.
    pause
    exit /b 1
)

echo [OK] JavaFX encontrado
echo.
echo [2] Compilando archivos Java...
javac -cp "%JAVAFX_LIB%\*" -d bin src/model/*.java src/view/*.java src/controller/*.java

if %ERRORLEVEL% neq 0 (
    echo.
    echo ERROR: Compilación fallida
    pause
    exit /b 1
)

echo [OK] Compilación exitosa
echo.
echo [3] Ejecutando aplicación...
java -cp "bin;%JAVAFX_LIB%\*" controller.Main

if %ERRORLEVEL% neq 0 (
    echo.
    echo ERROR: La aplicación no se ejecutó correctamente
    pause
    exit /b 1
)

pause
