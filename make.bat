@echo off
REM Qap Library Makefile for Windows

set JAVAC=javac
set JAVA=java
set JAVAC_FLAGS=-Xlint:unchecked
set JAVA_FLAGS=

set SRC_DIR=.
set EXAMPLES_DIR=examples
set BUILD_DIR=build
set DIST_DIR=dist

set MAIN_CLASS=Qap
set EXAMPLES_CLASS=examples.QapExamples

if "%1"=="build" (
    echo 🔨 Building Qap library...
    if not exist %BUILD_DIR% mkdir %BUILD_DIR%
    %JAVAC% %JAVAC_FLAGS% -d %BUILD_DIR% %SRC_DIR%/%MAIN_CLASS%.java
    echo ✅ Qap built successfully!
    goto :eof
)

if "%1"=="examples" (
    echo 📚 Building examples...
    if not exist %EXAMPLES_DIR% mkdir %EXAMPLES_DIR%
    %JAVAC% %JAVAC_FLAGS% -d %BUILD_DIR% -cp %BUILD_DIR% %EXAMPLES_DIR%/%EXAMPLES_CLASS%.java
    echo ✅ Examples built successfully!
    goto :eof
)

if "%1"=="run" (
    call :build
    call :examples
    echo 🚀 Running examples...
    %JAVA% %JAVA_FLAGS% -cp %BUILD_DIR% %EXAMPLES_CLASS%
    goto :eof
)

if "%1"=="clean" (
    echo 🧹 Cleaning build files...
    if exist %BUILD_DIR% rmdir /s /q %BUILD_DIR%
    if exist %DIST_DIR% rmdir /s /q %DIST_DIR%
    echo ✅ Clean completed!
    goto :eof
)

if "%1"=="dist" (
    call :build
    echo 📦 Creating distribution JAR...
    if not exist %DIST_DIR% mkdir %DIST_DIR%
    jar cf %DIST_DIR%/qap-library.jar -C %BUILD_DIR% .
    echo ✅ JAR created: %DIST_DIR%/qap-library.jar
    goto :eof
)

if "%1"=="test" (
    call :build
    call :examples
    call :run
    goto :eof
)

if "%1"=="" (
    echo Qap Library Build System for Windows
    echo.
    echo Available commands:
    echo   make build    - Build main library only
    echo   make examples - Build examples  
    echo   make run      - Build and run examples
    echo   make dist     - Create JAR distribution
    echo   make test     - Quick build and test
    echo   make clean    - Remove all build artifacts
    echo.
    echo Examples:
    echo   make run      - Build and run examples
    echo   make dist     - Create JAR file
    echo   make clean    - Clean everything
    goto :eof
)

:build
echo 🔨 Building Qap library...
if not exist %BUILD_DIR% mkdir %BUILD_DIR%
%JAVAC% %JAVAC_FLAGS% -d %BUILD_DIR% %SRC_DIR%/%MAIN_CLASS%.java
echo ✅ Qap built successfully!
exit /b

:examples  
echo 📚 Building examples...
if not exist %EXAMPLES_DIR% mkdir %EXAMPLES_DIR%
%JAVAC% %JAVAC_FLAGS% -d %BUILD_DIR% -cp %BUILD_DIR% %EXAMPLES_DIR%/%EXAMPLES_CLASS%.java
echo ✅ Examples built successfully!
exit /b

:eof
