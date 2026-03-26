# Building SocialNet Without Maven

This guide provides multiple options to build and run the SocialNet application without Maven.

## 🚀 Quick Start Options

### Option 1: Install Maven (Recommended)
```bash
# Run the installer script
install-maven.bat

# Then build and run
mvn clean compile
mvn spring-boot:run
```

### Option 2: Use Gradle
```bash
# Build with Gradle
gradle build
gradle bootRun
```

### Option 3: Manual Java Execution
```bash
# Requires downloading Spring Boot JARs manually
java -cp "target/classes;lib/*" com.socialnet.SocialNetworkApplication
```

## 📋 Detailed Instructions

### Option 1: Install Maven via Chocolatey

1. **Install Chocolatey** (if not already installed):
   ```powershell
   # Run PowerShell as Administrator
   Set-ExecutionPolicy Bypass -Scope Process -Force
   [System.Net.ServicePointManager]::SecurityProtocol = [System.Net.ServicePointManager]::SecurityProtocol -bor 3072
   iex ((New-Object System.Net.WebClient).DownloadString('https://community.chocolatey.org/install.ps1'))
   ```

2. **Install Maven**:
   ```bash
   choco install maven -y
   ```

3. **Build and Run**:
   ```bash
   mvn clean compile
   mvn spring-boot:run
   ```

### Option 2: Manual Maven Installation

1. **Download Maven**:
   - Go to: https://maven.apache.org/download.cgi
   - Download: `apache-maven-3.9.5-bin.zip`

2. **Extract and Setup**:
   ```bash
   # Extract to C:\Program Files\Apache\maven
   # Add C:\Program Files\Apache\maven\bin to PATH
   ```

3. **Verify Installation**:
   ```bash
   mvn --version
   ```

4. **Build and Run**:
   ```bash
   mvn clean compile
   mvn spring-boot:run
   ```

### Option 3: Use Gradle

1. **Download Gradle**:
   - Go to: https://gradle.org/releases/
   - Download: `gradle-8.5-bin.zip`

2. **Extract and Setup**:
   ```bash
   # Extract to C:\Program Files\Gradle
   # Add C:\Program Files\Gradle\gradle-8.5\bin to PATH
   ```

3. **Build and Run**:
   ```bash
   gradle build
   gradle bootRun
   ```

### Option 4: Manual Java Compilation

**Note**: This is complex and requires downloading all Spring Boot dependencies manually.

1. **Download Required JARs**:
   - Spring Boot Starter Web
   - Spring Boot Starter Thymeleaf
   - Spring Boot Starter Data JPA
   - MySQL Connector
   - Jackson (JSON processing)
   - And many more...

2. **Create lib directory**:
   ```bash
   mkdir lib
   # Place all downloaded JARs in lib/
   ```

3. **Compile manually**:
   ```bash
   javac -cp ".;lib/*" -d target/classes src/main/java/com/socialnet/*.java
   javac -cp ".;lib/*" -d target/classes src/main/java/com/socialnet/config/*.java
   javac -cp ".;lib/*" -d target/classes src/main/java/com/socialnet/controller/*.java
   javac -cp ".;lib/*" -d target/classes src/main/java/com/socialnet/model/*.java
   javac -cp ".;lib/*" -d target/classes src/main/java/com/socialnet/repository/*.java
   javac -cp ".;lib/*" -d target/classes src/main/java/com/socialnet/service/*.java
   ```

4. **Run manually**:
   ```bash
   java -cp "target/classes;lib/*" com.socialnet.SocialNetworkApplication
   ```

## 🛠️ Available Scripts

### Windows Batch Files

1. **`install-maven.bat`** - Installs Maven via Chocolatey
2. **`build-and-run.bat`** - Attempts manual compilation
3. **`run-with-java.bat`** - Shows all available options
4. **`gradlew.bat`** - Gradle wrapper (requires gradle-wrapper.jar)

### Build Files

1. **`pom.xml`** - Maven configuration
2. **`build.gradle`** - Gradle configuration

## 🔧 Troubleshooting

### Common Issues

1. **"mvn not recognized"**:
   - Install Maven or add to PATH
   - Use `install-maven.bat`

2. **"gradle not recognized"**:
   - Install Gradle or use Gradle wrapper
   - Download from https://gradle.org/releases/

3. **"javac not recognized"**:
   - Java JDK not installed or not in PATH
   - Install Java JDK 17+

4. **"Permission denied"**:
   - Run as Administrator
   - Check file permissions

### Dependencies Required

The application requires these main dependencies:
- Spring Boot Starter Web
- Spring Boot Starter Thymeleaf
- Spring Boot Starter Data JPA
- MySQL Connector (for production)
- Jackson (JSON processing)

## 🎯 Recommended Approach

**For Development:**
1. Use `install-maven.bat` to install Maven
2. Run `mvn spring-boot:run`
3. Access at `http://localhost:8080`

**For Production:**
1. Install Maven manually
2. Run `mvn clean package`
3. Deploy the generated JAR file

## 📊 Build Comparison

| Method | Ease | Speed | Dependencies | Recommended |
|--------|------|-------|--------------|-------------|
| Maven | ⭐⭐⭐⭐⭐ | ⭐⭐⭐⭐⭐ | Auto-download | ✅ Yes |
| Gradle | ⭐⭐⭐⭐ | ⭐⭐⭐⭐⭐ | Auto-download | ✅ Yes |
| Manual Java | ⭐⭐ | ⭐⭐ | Manual download | ❌ No |

## 🚀 Quick Commands

Once Maven is installed:
```bash
# Build
mvn clean compile

# Run
mvn spring-boot:run

# Package
mvn clean package

# Run JAR
java -jar target/social-network-1.0.0.jar
```

## 📞 Support

If you encounter issues:
1. Check Java version: `java -version`
2. Verify PATH environment variable
3. Run scripts as Administrator
4. Check firewall/antivirus settings
