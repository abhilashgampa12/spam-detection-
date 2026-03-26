@echo off
echo Running SocialNet Plain Java Version
echo ====================================
echo.

echo This demonstrates how the application would run without Spring Boot.
echo.
echo ⚠️  WARNING: This is a demonstration only!
echo    Spring Boot provides much more functionality.
echo.

REM Compile the plain Java version
echo Compiling plain Java version...
javac -d target/classes src/main/java/com/socialnet/plain/*.java

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ❌ Compilation failed!
    echo This plain Java version requires manual implementation of:
    echo - HTTP request parsing
    echo - Response generation
    echo - Session management
    echo - Database connections
    echo - Template processing
    echo.
    echo 💡 Recommendation: Use Spring Boot instead!
    echo.
    pause
    exit /b 1
)

echo.
echo ✅ Compilation successful!
echo.
echo 🚀 Starting plain Java server...
echo 🌐 Access at: http://localhost:8080
echo ⏹️  Press Ctrl+C to stop
echo.

REM Run the plain Java application
java -cp target/classes com.socialnet.plain.SocialNetPlainApp

echo.
echo Server stopped.
pause 