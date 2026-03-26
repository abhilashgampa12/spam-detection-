-- =====================================================
-- SocialNet MySQL Database Setup Script
-- =====================================================
-- This script creates the database, tables, and initial data
-- for the SocialNet social networking application
-- =====================================================

-- Create database
CREATE DATABASE IF NOT EXISTS socialnet CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- Use the database
USE socialnet;

-- =====================================================
-- Drop existing tables if they exist (for clean setup)
-- =====================================================
DROP TABLE IF EXISTS post_likes;
DROP TABLE IF EXISTS user_sent_requests;
DROP TABLE IF EXISTS user_friend_requests;
DROP TABLE IF EXISTS user_friends;
DROP TABLE IF EXISTS comments;
DROP TABLE IF EXISTS messages;
DROP TABLE IF EXISTS posts;
DROP TABLE IF EXISTS users;

-- =====================================================
-- Create tables
-- =====================================================

-- Users table
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    avatar VARCHAR(500),
    bio TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_username (username),
    INDEX idx_email (email),
    INDEX idx_created_at (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Posts table
CREATE TABLE posts (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    content TEXT NOT NULL,
    image VARCHAR(500),
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    is_spam BOOLEAN DEFAULT FALSE,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_user_id (user_id),
    INDEX idx_timestamp (timestamp),
    INDEX idx_is_spam (is_spam)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Comments table
CREATE TABLE comments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    post_id BIGINT NOT NULL,
    content TEXT NOT NULL,
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (post_id) REFERENCES posts(id) ON DELETE CASCADE,
    INDEX idx_user_id (user_id),
    INDEX idx_post_id (post_id),
    INDEX idx_timestamp (timestamp)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Messages table
CREATE TABLE messages (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    sender_id BIGINT NOT NULL,
    receiver_id BIGINT NOT NULL,
    content TEXT NOT NULL,
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    is_read BOOLEAN DEFAULT FALSE,
    FOREIGN KEY (sender_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (receiver_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_sender_id (sender_id),
    INDEX idx_receiver_id (receiver_id),
    INDEX idx_timestamp (timestamp),
    INDEX idx_is_read (is_read)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- User friends (many-to-many relationship)
CREATE TABLE user_friends (
    user_id BIGINT NOT NULL,
    friend_id BIGINT NOT NULL,
    PRIMARY KEY (user_id, friend_id),
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (friend_id) REFERENCES users(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- User friend requests (many-to-many relationship)
CREATE TABLE user_friend_requests (
    user_id BIGINT NOT NULL,
    requester_id BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (user_id, requester_id),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (requester_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_user_id (user_id),
    INDEX idx_requester_id (requester_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- User sent requests (many-to-many relationship)
CREATE TABLE user_sent_requests (
    user_id BIGINT NOT NULL,
    receiver_id BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (user_id, receiver_id),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (receiver_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_user_id (user_id),
    INDEX idx_receiver_id (receiver_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Post likes (many-to-many relationship)
CREATE TABLE post_likes (
    post_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (post_id, user_id),
    FOREIGN KEY (post_id) REFERENCES posts(id) ON DELETE CASCADE,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_post_id (post_id),
    INDEX idx_user_id (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =====================================================
-- Insert demo data
-- =====================================================

-- Insert demo users (passwords are BCrypt hashed)
INSERT INTO users (username, email, password, full_name, avatar, bio, created_at) VALUES
('admin', 'admin@demo.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDa', 'Admin User', 'https://images.pexels.com/photos/1239291/pexels-photo-1239291.jpeg?auto=compress&cs=tinysrgb&w=150&h=150&fit=crop', 'System administrator', NOW()),
('johnuser', 'user@demo.com', '$2a$10$8K1p/a0dL1LXMIgoEDFrwOfgqwAG6cXgQZ7H3VzqKqKqKqKqKqKqKq', 'John Smith', 'https://images.pexels.com/photos/220453/pexels-photo-220453.jpeg?auto=compress&cs=tinysrgb&w=150&h=150&fit=crop', 'Love connecting with people and sharing experiences!', NOW()),
('sarahjones', 'sarah@demo.com', '$2a$10$8K1p/a0dL1LXMIgoEDFrwOfgqwAG6cXgQZ7H3VzqKqKqKqKqKqKqKq', 'Sarah Jones', 'https://images.pexels.com/photos/774909/pexels-photo-774909.jpeg?auto=compress&cs=tinysrgb&w=150&h=150&fit=crop', 'Photographer and travel enthusiast 📸✈️', NOW());

-- Insert demo posts
INSERT INTO posts (user_id, content, timestamp) VALUES
(1, 'Welcome to SocialNet! This is a demo social networking platform built with Spring Boot and MySQL.', NOW() - INTERVAL 2 HOUR),
(2, 'Just joined this amazing social network! Looking forward to connecting with everyone here.', NOW() - INTERVAL 1 HOUR),
(3, 'Beautiful sunset from my latest photography session! 📸 #photography #sunset #nature', NOW() - INTERVAL 30 MINUTE),
(2, 'Had an amazing day at the park today! The weather was perfect for a picnic with friends.', NOW() - INTERVAL 15 MINUTE);

-- Insert a post with image
INSERT INTO posts (user_id, content, image, timestamp) VALUES
(3, 'Check out this amazing landscape I captured today! 📸 #photography #nature #landscape', 'https://images.pexels.com/photos/1563355/pexels-photo-1563355.jpeg?auto=compress&cs=tinysrgb&w=800', NOW() - INTERVAL 45 MINUTE);

-- Insert demo comments
INSERT INTO comments (user_id, post_id, content, timestamp) VALUES
(2, 1, 'Thanks for the welcome! Excited to be here.', NOW() - INTERVAL 1 HOUR 30 MINUTE),
(3, 1, 'Great platform! Looking forward to sharing my photos.', NOW() - INTERVAL 1 HOUR 15 MINUTE),
(1, 3, 'Amazing shot! The colors are beautiful.', NOW() - INTERVAL 20 MINUTE),
(2, 3, 'Wow! Where was this taken?', NOW() - INTERVAL 10 MINUTE);

-- Insert demo likes
INSERT INTO post_likes (post_id, user_id) VALUES
(1, 2), (1, 3),  -- Post 1 liked by John and Sarah
(2, 1),          -- Post 2 liked by Admin
(3, 1), (3, 2),  -- Post 3 liked by Admin and John
(4, 1), (4, 3),  -- Post 4 liked by Admin and Sarah
(5, 1), (5, 2);  -- Post 5 liked by Admin and John

-- Insert demo friend relationships
INSERT INTO user_friends (user_id, friend_id) VALUES
(1, 2), (2, 1),  -- Admin and John are friends
(1, 3), (3, 1);  -- Admin and Sarah are friends

-- Insert demo friend requests
INSERT INTO user_friend_requests (user_id, requester_id) VALUES
(2, 3);          -- Sarah has a pending friend request from John

INSERT INTO user_sent_requests (user_id, receiver_id) VALUES
(3, 2);          -- John has sent a friend request to Sarah

-- Insert demo messages
INSERT INTO messages (sender_id, receiver_id, content, timestamp) VALUES
(1, 2, 'Hi John! Welcome to SocialNet!', NOW() - INTERVAL 2 HOUR),
(2, 1, 'Thanks Admin! I\'m excited to be here.', NOW() - INTERVAL 1 HOUR 50 MINUTE),
(1, 3, 'Hi Sarah! Love your photography work.', NOW() - INTERVAL 1 HOUR 30 MINUTE),
(3, 1, 'Thank you! I\'ll be sharing more photos soon.', NOW() - INTERVAL 1 HOUR 15 MINUTE),
(2, 3, 'Hi Sarah! Would you like to be friends?', NOW() - INTERVAL 30 MINUTE);

-- Mark some messages as read
UPDATE messages SET is_read = TRUE WHERE id IN (1, 2, 3, 4);

-- =====================================================
-- Create views for easier querying
-- =====================================================

-- View for user profiles with friend count
CREATE VIEW user_profiles AS
SELECT 
    u.id,
    u.username,
    u.email,
    u.full_name,
    u.avatar,
    u.bio,
    u.created_at,
    COUNT(DISTINCT uf.friend_id) as friend_count,
    COUNT(DISTINCT p.id) as post_count
FROM users u
LEFT JOIN user_friends uf ON u.id = uf.user_id
LEFT JOIN posts p ON u.id = p.user_id
GROUP BY u.id;

-- View for post feed with user info and like count
CREATE VIEW post_feed AS
SELECT 
    p.id,
    p.content,
    p.image,
    p.timestamp,
    p.is_spam,
    u.id as user_id,
    u.username,
    u.full_name,
    u.avatar,
    COUNT(DISTINCT pl.user_id) as like_count,
    COUNT(DISTINCT c.id) as comment_count
FROM posts p
JOIN users u ON p.user_id = u.id
LEFT JOIN post_likes pl ON p.id = pl.post_id
LEFT JOIN comments c ON p.id = c.post_id
GROUP BY p.id
ORDER BY p.timestamp DESC;

-- View for friend requests
CREATE VIEW friend_requests_view AS
SELECT 
    ufr.user_id,
    ufr.requester_id,
    u1.full_name as user_name,
    u1.username as user_username,
    u1.avatar as user_avatar,
    u2.full_name as requester_name,
    u2.username as requester_username,
    u2.avatar as requester_avatar,
    ufr.created_at
FROM user_friend_requests ufr
JOIN users u1 ON ufr.user_id = u1.id
JOIN users u2 ON ufr.requester_id = u2.id;

-- =====================================================
-- Create stored procedures
-- =====================================================

DELIMITER //

-- Procedure to get user's feed (posts from friends and self)
CREATE PROCEDURE GetUserFeed(IN userId BIGINT, IN pageSize INT, IN pageOffset INT)
BEGIN
    SELECT 
        p.id,
        p.content,
        p.image,
        p.timestamp,
        p.is_spam,
        u.id as user_id,
        u.username,
        u.full_name,
        u.avatar,
        COUNT(DISTINCT pl.user_id) as like_count,
        COUNT(DISTINCT c.id) as comment_count,
        EXISTS(SELECT 1 FROM post_likes WHERE post_id = p.id AND user_id = userId) as is_liked
    FROM posts p
    JOIN users u ON p.user_id = u.id
    LEFT JOIN post_likes pl ON p.id = pl.post_id
    LEFT JOIN comments c ON p.id = c.post_id
    WHERE p.user_id = userId 
       OR p.user_id IN (SELECT friend_id FROM user_friends WHERE user_id = userId)
    GROUP BY p.id
    ORDER BY p.timestamp DESC
    LIMIT pageSize OFFSET pageOffset;
END //

-- Procedure to get conversation between two users
CREATE PROCEDURE GetConversation(IN user1Id BIGINT, IN user2Id BIGINT)
BEGIN
    SELECT 
        m.id,
        m.content,
        m.timestamp,
        m.is_read,
        m.sender_id,
        u.username as sender_username,
        u.full_name as sender_name,
        u.avatar as sender_avatar
    FROM messages m
    JOIN users u ON m.sender_id = u.id
    WHERE (m.sender_id = user1Id AND m.receiver_id = user2Id)
       OR (m.sender_id = user2Id AND m.receiver_id = user1Id)
    ORDER BY m.timestamp;
END //

-- Procedure to get unread message count for a user
CREATE PROCEDURE GetUnreadMessageCount(IN userId BIGINT)
BEGIN
    SELECT COUNT(*) as unread_count
    FROM messages
    WHERE receiver_id = userId AND is_read = FALSE;
END //

DELIMITER ;

-- =====================================================
-- Create indexes for better performance
-- =====================================================

-- Composite indexes for better query performance
CREATE INDEX idx_posts_user_timestamp ON posts(user_id, timestamp);
CREATE INDEX idx_messages_sender_receiver ON messages(sender_id, receiver_id);
CREATE INDEX idx_messages_receiver_read ON messages(receiver_id, is_read);
CREATE INDEX idx_comments_post_timestamp ON comments(post_id, timestamp);

-- =====================================================
-- Grant permissions (adjust as needed for your setup)
-- =====================================================

-- Create a dedicated user for the application (optional)
-- CREATE USER 'socialnet_user'@'localhost' IDENTIFIED BY 'your_secure_password';
-- GRANT SELECT, INSERT, UPDATE, DELETE ON socialnet.* TO 'socialnet_user'@'localhost';
-- FLUSH PRIVILEGES;

-- =====================================================
-- Final verification queries
-- =====================================================

-- Verify the setup
SELECT 'Database setup completed successfully!' as status;

-- Show table information
SELECT 
    TABLE_NAME,
    TABLE_ROWS,
    ROUND(((DATA_LENGTH + INDEX_LENGTH) / 1024 / 1024), 2) AS 'Size (MB)'
FROM information_schema.TABLES 
WHERE TABLE_SCHEMA = 'socialnet'
ORDER BY TABLE_NAME;

-- Show demo data counts
SELECT 'Users' as table_name, COUNT(*) as count FROM users
UNION ALL
SELECT 'Posts', COUNT(*) FROM posts
UNION ALL
SELECT 'Comments', COUNT(*) FROM comments
UNION ALL
SELECT 'Messages', COUNT(*) FROM messages
UNION ALL
SELECT 'Friendships', COUNT(*) FROM user_friends
UNION ALL
SELECT 'Friend Requests', COUNT(*) FROM user_friend_requests
UNION ALL
SELECT 'Post Likes', COUNT(*) FROM post_likes;

-- =====================================================
-- Usage Instructions
-- =====================================================
/*
1. Open SQLYog and connect to your MySQL server
2. Open this script file in SQLYog
3. Execute the entire script (Ctrl+Shift+E or Execute All)
4. The database 'socialnet' will be created with all tables and demo data
5. Update your application.properties file to use MySQL instead of H2:

# MySQL Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/socialnet?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA Configuration
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect

6. Add MySQL dependency to pom.xml:
<dependency>
    <groupId>mysql</groupId>
    <artifactId>mysql-connector-java</artifactId>
    <version>8.0.33</version>
</dependency>

7. Restart your Spring Boot application
*/ 