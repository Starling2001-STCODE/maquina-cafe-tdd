@echo off
rem Compila y abre la maquina de cafe en consola. Requiere Java 11 o superior en el PATH.
chcp 65001 > nul
cd /d "%~dp0"
if not exist bin mkdir bin
javac -encoding UTF-8 -d bin src\main\java\maquinacafe\*.java || goto :error
java -Dfile.encoding=UTF-8 -cp bin maquinacafe.App
pause
exit /b
:error
echo No se pudo compilar. Verifique que Java este instalado.
pause
