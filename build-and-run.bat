@echo off
echo Building SocialNet Application...
echo.

REM Create directories if they don't exist
if not exist "target\classes" mkdir "target\classes"
if not exist "target\lib" mkdir "target\lib"

REM Download dependencies manually (this is a simplified approach)
echo Downloading dependencies...
echo Note: This is a simplified build process
echo.

REM Compile Java files
echo Compiling Java source files...
javac -cp ".;target/lib/*" -d target/classes src/main/java/com/socialnet/*.java
javac -cp ".;target/lib/*" -d target/classes src/main/java/com/socialnet/config/*.java
javac -cp ".;target/lib/*" -d target/classes src/main/java/com/socialnet/controller/*.java
javac -cp ".;target/lib/*" -d target/classes src/main/java/com/socialnet/model/*.java
javac -cp ".;target/lib/*" -d target/classes src/main/java/com/socialnet/repository/*.java
javac -cp ".;target/lib/*" -d target/classes src/main/java/com/socialnet/service/*.java

if %ERRORLEVEL% NEQ 0 (
    echo Compilation failed!
    echo.
    echo This manual compilation approach requires all Spring Boot dependencies.
    echo Please install Maven or Gradle for a proper build.
    pause
    exit /b 1
)

echo Compilation successful!
echo.
echo To run the application, you need Spring Boot dependencies.
echo Please install Maven or use the Gradle wrapper.
echo.
pause
