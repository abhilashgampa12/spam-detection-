# SQLYog MySQL Database Setup Guide for SocialNet

This guide will help you set up the MySQL database for the SocialNet application using SQLYog.

## Prerequisites

1. **MySQL Server** installed and running on your system
2. **SQLYog** installed on your system
3. **Java 17+** and **Maven** for running the application

## Step 1: Connect to MySQL Server

1. Open **SQLYog**
2. Click **New Connection** or **File → New → Connection**
3. Enter your MySQL connection details:
   - **Connection Name**: `SocialNet Local`
   - **Host Address**: `localhost`
   - **Port**: `3306`
   - **Username**: `root` (or your MySQL username)
   - **Password**: Your MySQL password
4. Click **Test Connection** to verify
5. Click **Save** and then **Connect**

## Step 2: Create the Database

### Option A: Using SQLYog GUI
1. Right-click on the connection in the left panel
2. Select **Create Database**
3. Enter database name: `socialnet`
4. Select character set: `utf8mb4`
5. Select collation: `utf8mb4_unicode_ci`
6. Click **OK**

### Option B: Using SQL Script
1. Open the `socialnet_mysql_setup.sql` file in SQLYog
2. The script will automatically create the database

## Step 3: Execute the Setup Script

1. **Open the SQL Script**:
   - In SQLYog, go to **File → Open**
   - Navigate to the `database/socialnet_mysql_setup.sql` file
   - Click **Open**

2. **Execute the Script**:
   - Press **Ctrl + Shift + E** or click **Execute All** button
   - Alternatively, go to **Query → Execute All**

3. **Verify Execution**:
   - Check the output panel for any errors
   - You should see "Database setup completed successfully!"

## Step 4: Verify Database Setup

After executing the script, you should see:

### Tables Created:
- `users` - User accounts and profiles
- `posts` - Social media posts
- `comments` - Comments on posts
- `messages` - Private messages
- `user_friends` - Friend relationships
- `user_friend_requests` - Pending friend requests
- `user_sent_requests` - Sent friend requests
- `post_likes` - Post likes

### Views Created:
- `user_profiles` - User profiles with statistics
- `post_feed` - Posts with user info and engagement
- `friend_requests_view` - Friend requests with user details

### Demo Data:
- 3 demo users (Admin, John, Sarah)
- 5 demo posts
- 4 demo comments
- 5 demo messages
- Friend relationships and requests
- Post likes

## Step 5: Configure Application

1. **Update Application Properties**:
   - Open `src/main/resources/application-mysql.properties`
   - Replace `your_mysql_password` with your actual MySQL password
   - Save the file

2. **Run the Application**:
   ```bash
   mvn spring-boot:run -Dspring.profiles.active=mysql
   ```

## Step 6: Test the Application

1. Open your browser and go to: `http://localhost:8080`
2. Login with demo accounts:
   - **Admin**: `admin@demo.com` / `admin123`
   - **User**: `user@demo.com` / `user123`
   - **Sarah**: `sarah@demo.com` / `sarah123`

## Troubleshooting

### Common Issues:

1. **Connection Failed**:
   - Verify MySQL server is running
   - Check username/password
   - Ensure port 3306 is accessible

2. **Access Denied**:
   - Make sure your MySQL user has sufficient privileges
   - Try using root user for testing

3. **Character Set Issues**:
   - Ensure database uses `utf8mb4` character set
   - Check connection string includes proper encoding

4. **Script Execution Errors**:
   - Make sure you're connected to the correct MySQL server
   - Check if tables already exist (drop them first if needed)
   - Verify MySQL version compatibility (8.0+ recommended)

### Useful SQLYog Features:

1. **Database Browser**: Navigate tables, views, and stored procedures
2. **Query Editor**: Write and execute custom queries
3. **Data Grid**: View and edit table data
4. **Schema Designer**: Visual database design
5. **Backup/Restore**: Database backup functionality

## Database Schema Overview

```
users (1) ←→ (many) posts
users (1) ←→ (many) comments
users (1) ←→ (many) messages
users (many) ←→ (many) users (friends)
users (many) ←→ (many) users (friend requests)
posts (many) ←→ (many) users (likes)
posts (1) ←→ (many) comments
```

## Performance Tips

1. **Indexes**: The script creates optimal indexes for common queries
2. **Connection Pool**: Configured for 10 concurrent connections
3. **Query Optimization**: Use the provided stored procedures for complex queries
4. **Monitoring**: Use SQLYog's query analyzer for slow queries

## Backup and Maintenance

### Create Backup:
1. Right-click on `socialnet` database in SQLYog
2. Select **Backup Database**
3. Choose backup location and options
4. Click **Start Backup**

### Restore Backup:
1. Right-click on connection
2. Select **Restore Database**
3. Choose backup file
4. Click **Start Restore**

## Next Steps

After successful setup:
1. Test all application features
2. Create additional users
3. Add more posts and interactions
4. Monitor database performance
5. Set up regular backups

## Support

If you encounter issues:
1. Check the troubleshooting section above
2. Verify MySQL server logs
3. Check application logs for detailed error messages
4. Ensure all prerequisites are met 