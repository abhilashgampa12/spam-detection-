# Manual Maven Installation Guide

## 🚀 Quick Installation Options

### Option 1: Use PowerShell Script (Recommended)
```powershell
# Run PowerShell as Administrator
.\install-maven.ps1
```

### Option 2: Use Batch Script (Fixed)
```cmd
# Run Command Prompt as Administrator
install-maven.bat
```

### Option 3: Manual Installation
Follow the steps below to install Maven manually.

## 📋 Manual Installation Steps

### Step 1: Download Maven
1. Go to: https://maven.apache.org/download.cgi
2. Download: `apache-maven-3.9.5-bin.zip`
3. Extract to: `C:\Program Files\Apache\maven`

### Step 2: Set Environment Variables
1. Open System Properties (Win + Pause/Break)
2. Click "Environment Variables"
3. Under "System Variables", click "New"
4. Variable name: `MAVEN_HOME`
5. Variable value: `C:\Program Files\Apache\maven`
6. Click "OK"

### Step 3: Add to PATH
1. In System Variables, find "Path"
2. Click "Edit"
3. Click "New"
4. Add: `%MAVEN_HOME%\bin`
5. Click "OK" on all dialogs

### Step 4: Verify Installation
1. Open new Command Prompt
2. Run: `mvn --version`
3. You should see Maven version information

## 🔧 Alternative: Use Chocolatey

### Install Chocolatey First
```powershell
# Run PowerShell as Administrator
Set-ExecutionPolicy Bypass -Scope Process -Force
[System.Net.ServicePointManager]::SecurityProtocol = [System.Net.ServicePointManager]::SecurityProtocol -bor 3072
iex ((New-Object System.Net.WebClient).DownloadString('https://community.chocolatey.org/install.ps1'))
```

### Install Maven with Chocolatey
```cmd
# Run Command Prompt as Administrator
choco install maven -y
```

## 🎯 After Installation

### Build the Project
```cmd
cd C:\Users\Sandeep\SocialNet
mvn clean compile
```

### Run the Application
```cmd
mvn spring-boot:run
```

### Access the Application
Open browser and go to: `http://localhost:8080`

## 🔑 Demo Accounts
- **Admin**: `admin@demo.com` / `admin123`
- **User**: `user@demo.com` / `user123`
- **Sarah**: `sarah@demo.com` / `sarah123`

## 🆘 Troubleshooting

### "mvn is not recognized"
- Restart Command Prompt after installation
- Check PATH environment variable
- Verify MAVEN_HOME is set correctly

### Permission Denied
- Run Command Prompt as Administrator
- Check antivirus/firewall settings

### Download Issues
- Try different download mirrors
- Use VPN if needed
- Check internet connection

## 📞 Support

If you encounter issues:
1. Check Java installation: `java -version`
2. Verify Maven installation: `mvn --version`
3. Check environment variables
4. Restart Command Prompt

## 🎉 Success!

Once Maven is installed, you can:
- Build: `mvn clean compile`
- Run: `mvn spring-boot:run`
- Package: `mvn clean package`
- Test: `mvn test`

Your SocialNet application will be ready to run! 🚀 