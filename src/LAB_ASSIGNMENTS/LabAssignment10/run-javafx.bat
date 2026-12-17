
@echo off
set "JAVA_HOME=D:\JAVA JDK 21"
set "FX=C:\javafx-sdk-21.0.13.1\lib"
set "PATH=%JAVA_HOME%\bin;%PATH%"

cd /d "%~dp0"

for /r %%F in (Program1.java) do (
    if exist "%%F" (
        echo Found: %%F
        set "FILE=%%F"
        goto FOUND
    )
)

echo ERROR: Program1.java not found in this folder or its subfolders.
pause
exit /b 1

:FOUND
if not exist out mkdir out

"%JAVA_HOME%\bin\javac" --module-path "%FX%" --add-modules javafx.controls -d out "%FILE%"

if errorlevel 1 (
    echo Compilation failed!
    pause
    exit /b 1
)

"%JAVA_HOME%\bin\java" --module-path "%FX%" --add-modules javafx.controls -cp out LAB_ASSIGNMENTS.LabAssignment10.Program1

pause
