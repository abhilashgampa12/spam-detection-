# Spam Text Detection Over Social Media Usage: A Supervised Sampling Approach for the Social Web of Things - Java Spring Boot Setup & Running Guide

A complete guide to set up and run the application for spam text detection over social media usage using a supervised sampling approach for the Social Web of Things.

## 📋 Prerequisites

Before you begin, ensure you have the following installed on your system:

### Required Software
- **Java 17 or higher** - [Download from Oracle](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://adoptium.net/)
- **Maven 3.6 or higher** - [Download from Apache Maven](https://maven.apache.org/download.cgi)
- **Git** (optional) - [Download from Git](https://git-scm.com/downloads)

### Optional Software
- **MySQL 8.0 or higher** - [Download from MySQL](https://dev.mysql.com/downloads/mysql/)
- **SQLYog** (for MySQL management) - [Download from SQLYog](https://www.webyog.com/product/sqlyog)
- **IDE** (IntelliJ IDEA, Eclipse, VS Code) - Recommended for development

## 🔧 Installation & Setup

### Step 1: Verify Prerequisites

Open a terminal/command prompt and verify your installations:

```bash
# Check Java version
java -version

# Check Maven version
mvn -version

# Check Git version (optional)
git --version
```

Expected output for Java:
```
openjdk version "17.0.x" 2023-xx-xx
OpenJDK Runtime Environment (build 17.0.x+xx-xx)
OpenJDK 64-Bit Server VM (build 17.0.x+xx-xx, mixed mode, sharing)
```

Expected output for Maven:
```
Apache Maven 3.8.x (xxxxx)
Maven home: /path/to/maven
Java version: 17.0.x, vendor: Oracle Corporation
```

### Step 2: Clone/Download the Project

If you have Git installed:
```bash
git clone <repository-url>
cd SocialNet
```

Or download and extract the project files to a directory named `SocialNet`.

### Step 3: Project Structure Verification

Ensure your project structure looks like this:
```
SocialNet/
├── src/
│   └── main/
│       ├── java/com/socialnet/
│       │   ├── config/
│       │   ├── controller/
│       │   ├── model/
│       │   ├── repository/
│       │   ├── service/
│       │   └── SocialNetworkApplication.java
│       └── resources/
│           ├── templates/
│           ├── application.properties
│           └── application-mysql.properties
├── database/
│   ├── socialnet_mysql_setup.sql
│   └── SQLYOG_SETUP_GUIDE.md
├── pom.xml
├── README.md
└── README1.md
```

## 🚀 Running the Application

### Option 1: Using H2 Database (Recommended for Development)

The application comes pre-configured with H2 in-memory database, which is perfect for development and testing.

#### Step 1: Build the Project
```bash
# Navigate to project directory
cd SocialNet

# Clean and build the project
mvn clean compile
```

#### Step 2: Run the Application
```bash
# Start the application
mvn spring-boot:run
```

#### Step 3: Access the Application
Open your web browser and navigate to:
```
http://localhost:8080
```

You should see the login page. The application will automatically create demo data on startup.

### Option 2: Using MySQL Database (Recommended for Production)

#### Step 1: Set Up MySQL Database

1. **Install MySQL** if not already installed
2. **Start MySQL service**
3. **Create the database**:
   ```sql
   CREATE DATABASE socialnet CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```

#### Step 2: Run Database Setup Script

1. Open MySQL command line or a MySQL client (like SQLYog)
2. Connect to your MySQL server
3. Select the database: `USE socialnet;`
4. Run the setup script from `database/socialnet_mysql_setup.sql`

#### Step 3: Configure Application Properties

Edit `src/main/resources/application-mysql.properties`:
```properties
# Update these values with your MySQL credentials
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password
```