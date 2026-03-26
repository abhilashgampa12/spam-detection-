@echo off
echo SocialNet Application - Java Runner
echo ===================================
echo.

echo This script provides options to run the SocialNet application
echo without Maven or Gradle.
echo.

echo Option 1: Install Maven (Recommended)
echo -------------------------------------
echo 1. Download Maven from: https://maven.apache.org/download.cgi
echo 2. Extract to C:\Program Files\Apache\maven
echo 3. Add C:\Program Files\Apache\maven\bin to your PATH
echo 4. Run: mvn spring-boot:run
echo.

echo Option 2: Use Gradle Wrapper
echo -----------------------------
echo 1. Download Gradle from: https://gradle.org/releases/
echo 2. Extract and add to PATH
echo 3. Run: gradle bootRun
echo.

echo Option 3: Manual Java Execution
echo -------------------------------
echo This requires all Spring Boot JARs in the classpath:
echo java -cp "target/classes;spring-boot-jars/*" com.socialnet.SocialNetworkApplication
echo.

echo Option 4: Download Pre-built JAR
echo --------------------------------
echo 1. Download Spring Boot JARs manually
echo 2. Place in lib/ directory
echo 3. Run with classpath
echo.

echo Current Status:
echo - Java: Available (version 23)
echo - Maven: Not available
echo - Gradle: Not available
echo.

echo Recommended Action:
echo Run install-maven.bat to install Maven automatically
echo.

pause
