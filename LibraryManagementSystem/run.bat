@echo off
REM Compile and run from the command line (Windows)
if not exist bin mkdir bin
javac -d bin src\main\*.java src\model\*.java src\service\*.java src\ui\*.java
if %errorlevel% neq 0 exit /b %errorlevel%
java -cp bin main.Main
