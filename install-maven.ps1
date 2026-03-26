# SocialNet Maven Installation Script
# Run this script as Administrator

Write-Host "Installing Maven for SocialNet Application..." -ForegroundColor Green
Write-Host ""

# Check if Maven is already installed
try {
    $mvnVersion = mvn --version 2>$null
    if ($mvnVersion) {
        Write-Host "Maven is already installed!" -ForegroundColor Yellow
        Write-Host $mvnVersion
        Write-Host ""
        Write-Host "You can now build the project with:" -ForegroundColor Green
        Write-Host "mvn clean compile"
        Write-Host "mvn spring-boot:run"
        Read-Host "Press Enter to continue"
        exit 0
    }
} catch {
    # Maven not found, continue with installation
}

# Check if Chocolatey is installed
try {
    $chocoVersion = choco --version 2>$null
    if ($chocoVersion) {
        Write-Host "Chocolatey is installed. Installing Maven..." -ForegroundColor Green
        Write-Host ""
        
        # Install Maven using Chocolatey
        choco install maven -y
        
        if ($LASTEXITCODE -eq 0) {
            Write-Host ""
            Write-Host "Maven installed successfully!" -ForegroundColor Green
            Write-Host ""
            
            # Refresh environment variables
            refreshenv
            
            # Verify installation
            try {
                $mvnVersion = mvn --version 2>$null
                if ($mvnVersion) {
                    Write-Host "Maven installation verified!" -ForegroundColor Green
                    Write-Host $mvnVersion
                    Write-Host ""
                    Write-Host "Now you can build the project with:" -ForegroundColor Green
                    Write-Host "mvn clean compile"
                    Write-Host "mvn spring-boot:run"
                    Write-Host ""
                    Write-Host "Or simply run: build-and-run.bat" -ForegroundColor Cyan
                } else {
                    Write-Host "Maven installation completed but not found in PATH." -ForegroundColor Yellow
                    Write-Host "Please restart your PowerShell session and try again." -ForegroundColor Yellow
                }
            } catch {
                Write-Host "Maven installation completed but not found in PATH." -ForegroundColor Yellow
                Write-Host "Please restart your PowerShell session and try again." -ForegroundColor Yellow
            }
        } else {
            Write-Host ""
            Write-Host "Maven installation failed!" -ForegroundColor Red
            Write-Host ""
            Write-Host "Please try one of these alternatives:" -ForegroundColor Yellow
            Write-Host "1. Download Maven manually from: https://maven.apache.org/download.cgi"
            Write-Host "2. Use Gradle instead: gradle build"
            Write-Host "3. Use the plain Java version: run-plain-java.bat"
        }
    } else {
        throw "Chocolatey not found"
    }
} catch {
    Write-Host "Chocolatey is not installed." -ForegroundColor Yellow
    Write-Host ""
    Write-Host "Installing Chocolatey..." -ForegroundColor Green
    Write-Host ""
    
    # Install Chocolatey
    Set-ExecutionPolicy Bypass -Scope Process -Force
    [System.Net.ServicePointManager]::SecurityProtocol = [System.Net.ServicePointManager]::SecurityProtocol -bor 3072
    iex ((New-Object System.Net.WebClient).DownloadString('https://community.chocolatey.org/install.ps1'))
    
    if ($LASTEXITCODE -eq 0) {
        Write-Host ""
        Write-Host "Chocolatey installed successfully!" -ForegroundColor Green
        Write-Host "Please run this script again to install Maven." -ForegroundColor Yellow
    } else {
        Write-Host ""
        Write-Host "Chocolatey installation failed!" -ForegroundColor Red
        Write-Host ""
        Write-Host "Please try one of these alternatives:" -ForegroundColor Yellow
        Write-Host "1. Download Maven manually from: https://maven.apache.org/download.cgi"
        Write-Host "2. Use Gradle instead: gradle build"
        Write-Host "3. Use the plain Java version: run-plain-java.bat"
    }
}

Write-Host ""
Read-Host "Press Enter to continue" 