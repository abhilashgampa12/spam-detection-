# Spam Text Detection Over Social Media Usage: A Supervised Sampling Approach for the Social Web of Things

A modern social networking application focused on spam text detection, built with Java Spring Boot, Thymeleaf, and MySQL database. This project demonstrates a supervised sampling approach for the Social Web of Things.

## Features

- **User Authentication**: Register, login, and logout functionality
- **Social Feed**: Create, view, like, and delete posts
- **User Profiles**: View and edit user profiles
- **Friends System**: Send friend requests, accept/reject requests, manage friends
- **Messaging**: Send and receive private messages
- **Admin Panel**: Manage users and moderate content (admin only)
- **Spam Detection**: Automatic detection and flagging of spam content
- **Responsive Design**: Modern UI built with Tailwind CSS

## Technology Stack

- **Backend**: Java 17, Spring Boot 3.2.0
- **Database**: MySQL
- **Template Engine**: Thymeleaf
- **Security**: Simple session-based authentication with plain text passwords
- **Frontend**: HTML, CSS (Tailwind CSS), JavaScript
- **Build Tool**: Maven

## Project Structure

```
src/
├── main/
│   ├── java/com/socialnet/
│   │   ├── config/           # Configuration classes
│   │   ├── controller/       # REST controllers
│   │   ├── model/           # JPA entities
│   │   ├── repository/      # Data access layer
│   │   ├── service/         # Business logic
│   │   └── SocialNetworkApplication.java
│   └── resources/
│       ├── templates/       # Thymeleaf templates
│       └── application.properties
└── test/                    # Test files
```

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

## Installation and Setup

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd social-network
   ```

2. **Build the project**
   ```bash
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the application**
   - Open your browser and go to: `http://localhost:8080`
   - The application will automatically create demo data on first run

## Demo Accounts

The application comes with pre-configured demo accounts:

- **Admin User**
  - Email: `admin@demo.com`
  - Password: `admin123`
  - Role: Administrator with access to admin panel

- **Regular User**
  - Email: `user@demo.com`
  - Password: `user123`
  - Role: Regular user

- **Sarah Jones**
  - Email: `sarah@demo.com`
  - Password: `sarah123`
  - Role: Regular user

## Features in Detail

### Authentication
- User registration with validation
- Simple login with plain text password comparison
- Session management
- Logout functionality

### Social Feed
- Create posts with text and optional images
- View posts from friends and yourself
- Like/unlike posts
- Delete your own posts
- Pagination for large feeds

### User Management
- User profiles with avatars and bios
- Friend request system
- Accept/reject friend requests
- View friends list
- Remove friends

### Messaging
- Send private messages to friends
- View conversation history
- Mark messages as read/unread
- Real-time message updates

### Admin Features
- View all users
- Manage user accounts
- View and moderate spam posts
- System statistics

### Spam Detection
- Automatic detection of spam content
- Keyword-based filtering
- Pattern recognition
- Manual moderation tools

## Database Schema

The application uses the following main entities:

- **User**: User accounts with profile information
- **Post**: Social media posts with content and metadata
- **Comment**: Comments on posts
- **Message**: Private messages between users

## API Endpoints

### Authentication
- `GET /login` - Login page
- `POST /login` - Process login
- `GET /register` - Registration page
- `POST /register` - Process registration
- `GET /logout` - Logout

### Feed
- `GET /feed` - View social feed
- `POST /post/create` - Create new post
- `POST /post/{id}/like` - Like/unlike post
- `GET /post/{id}` - View specific post
- `POST /post/{id}/delete` - Delete post

### User Management
- `GET /profile` - User profile
- `POST /profile/update` - Update profile
- `GET /friends` - Friends list
- `POST /friends/request/{id}` - Send friend request
- `POST /friends/accept/{id}` - Accept friend request
- `POST /friends/reject/{id}` - Reject friend request

### Admin
- `GET /admin` - Admin panel
- `GET /admin/users` - Manage users
- `GET /admin/spam` - View spam posts

## Configuration

The application can be configured through `application.properties`:

- Database settings
- Server port
- File upload limits
- Logging levels

## Development

### Running in Development Mode
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

### Running Tests
```bash
mvn test
```

### Database Console
- H2 Console: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:socialnet`
- Username: `sa`
- Password: (empty)

## Deployment

### JAR Deployment
```bash
mvn clean package
java -jar target/social-network-1.0.0.jar
```

### Docker Deployment
```bash
docker build -t social-network .
docker run -p 8080:8080 social-network
```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Submit a pull request

## License

This project is licensed under the MIT License.

## Support

For support and questions, please open an issue in the repository.

## Changelog

### Version 1.0.0
- Initial release
- Basic social networking features
- User authentication
- Post creation and management
- Friend system
- Messaging
- Admin panel
- Spam detection 