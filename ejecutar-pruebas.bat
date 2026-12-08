@echo off
rem Compila y corre las 23 pruebas con JUnit 4. Requiere Java 11 o superior en el PATH.
cd /d "%~dp0"
if exist bin rmdir /s /q bin
mkdir bin
dir /s /b src\*.java > bin\fuentes.txt
javac -encoding UTF-8 -cp "lib\junit-4.13.2.jar;lib\hamcrest-core-1.3.jar" -d bin @bin\fuentes.txt || goto :error
java -cp "bin;lib\junit-4.13.2.jar;lib\hamcrest-core-1.3.jar" org.junit.runner.JUnitCore maquinacafe.TestVaso maquinacafe.TestCafetera maquinacafe.TestAzuquero maquinacafe.TestMaquinaDeCafe maquinacafe.TestMejorasRefactor
pause
exit /b
:error
echo No se pudo compilar. Verifique que Java este instalado.
pause
