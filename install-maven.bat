@echo off
echo Installing Maven for SocialNet Application...
echo.

REM Check if Chocolatey is installed
where choco >nul 2>&1
if %ERRORLEVEL% NEQ 0 (
    echo Chocolatey is not installed. Installing Chocolatey first...
    echo.
    echo Please run PowerShell as Administrator and execute:
    echo Set-ExecutionPolicy Bypass -Scope Process -Force; [System.Net.ServicePointManager]::SecurityProtocol = [System.Net.ServicePointManager]::SecurityProtocol -bor 3072; iex ((New-Object System.Net.WebClient).DownloadString('https://community.chocolatey.org/install.ps1'))
    echo.
    echo After installing Chocolatey, run this script again.
    pause
    exit /b 1
)

echo Installing Maven...
choco install maven -y

if %ERRORLEVEL% NEQ 0 (
    echo Maven installation failed!
    echo Please try installing manually from: https://maven.apache.org/download.cgi
    pause
    exit /b 1
)

echo.
echo Maven installed successfully!
echo.
echo Now you can build the project with:
echo mvn clean compile
echo mvn spring-boot:run
echo.
pause
