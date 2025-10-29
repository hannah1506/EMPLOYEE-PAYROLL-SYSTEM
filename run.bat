@echo off
echo ====================================
echo    EMPLOYEE PAYROLL SYSTEM
echo ====================================
echo.
echo Compiling Java files...
javac src/*.java

if %errorlevel% equ 0 (
    echo.
    echo Compilation successful!
    echo.
    echo Running the program...
    echo ====================================
    java -cp src Main
) else (
    echo.
    echo Compilation failed! Please check your Java files.
)

echo.
pause