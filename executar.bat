@echo off
chcp 65001 > nul
cd /d "%~dp0"

if not exist out mkdir out

echo Compilando o projeto...
javac -encoding UTF-8 -d out src\main\java\com\controlefinanceiro\*.java

if errorlevel 1 (
    echo.
    echo Erro na compilacao. Verifique se o JDK 21 esta instalado.
    pause
    exit /b 1
)

echo.
echo Iniciando Controle Financeiro...
echo.
java -cp out com.controlefinanceiro.Main
echo.
pause
