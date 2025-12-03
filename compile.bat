@echo off
echo Compiling Hackathon Management System...
echo.

REM Create bin directory if it doesn't exist
if not exist bin mkdir bin

REM Compile all Java files
javac -d bin -sourcepath src src/model/*.java src/util/*.java src/controller/*.java src/view/*.java src/manager/*.java

if %ERRORLEVEL% EQU 0 (
    echo Compilation successful!
    echo.
    echo To run the application, use: run.bat
) else (
    echo Compilation failed!
    pause
    exit /b 1
)

pause
