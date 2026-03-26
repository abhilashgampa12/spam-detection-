# Running SocialNet Without Spring Boot

Converting from Spring Boot to plain Java is possible but requires significant refactoring. Here are the options:

## 🚨 **Challenges of Removing Spring Boot**

### What Spring Boot Provides:
- **Web Server** (Tomcat/Undertow)
- **Dependency Injection** (Spring IoC)
- **Database Integration** (JPA/Hibernate)
- **Template Engine** (Thymeleaf)
- **Request Mapping** (Controllers)
- **Session Management**
- **Configuration Management**

### What We'd Need to Replace:
- **Web Server**: Jetty, Tomcat, or custom HTTP server
- **DI Container**: Manual dependency management
- **Database**: Raw JDBC or manual Hibernate setup
- **Templates**: Manual template processing
- **Routing**: Custom request routing
- **Sessions**: Manual session management

## 🔄 **Conversion Options**

### Option 1: Plain Java + Jetty (Recommended)
```java
// Main application class
public class SocialNetApp {
    public static void main(String[] args) throws Exception {
        Server server = new Server(8080);
        
        // Configure servlets
        ServletContextHandler context = new ServletContextHandler(ServletContextHandler.SESSIONS);
        context.setContextPath("/");
        
        // Add servlets
        context.addServlet(new ServletHolder(new LoginServlet()), "/login");
        context.addServlet(new ServletHolder(new FeedServlet()), "/feed");
        // ... more servlets
        
        server.setHandler(context);
        server.start();
        server.join();
    }
}
```

### Option 2: Plain Java + Custom HTTP Server
```java
// Custom HTTP server
public class SimpleHttpServer {
    private ServerSocket serverSocket;
    private Map<String, HttpHandler> routes = new HashMap<>();
    
    public void start(int port) throws IOException {
        serverSocket = new ServerSocket(port);
        System.out.println("Server started on port " + port);
        
        while (true) {
            Socket clientSocket = serverSocket.accept();
            handleRequest(clientSocket);
        }
    }
    
    private void handleRequest(Socket clientSocket) {
        // Manual HTTP request parsing
        // Manual response generation
        // Manual session management
    }
}
```

### Option 3: Minimal Spring (No Spring Boot)
```java
// Use Spring Framework without Spring Boot
@Configuration
@EnableWebMvc
public class WebConfig extends WebMvcConfigurerAdapter {
    // Manual configuration
}

// Manual servlet setup
public class WebInitializer implements WebApplicationInitializer {
    @Override
    public void onStartup(ServletContext container) {
        // Manual servlet registration
    }
}
```

## 📋 **Required Changes**

### 1. Replace Spring Boot Dependencies
```xml
<!-- Remove Spring Boot -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>

<!-- Add plain Java alternatives -->
<dependency>
    <groupId>org.eclipse.jetty</groupId>
    <artifactId>jetty-server</artifactId>
    <version>11.0.15</version>
</dependency>
<dependency>
    <groupId>org.eclipse.jetty</groupId>
    <artifactId>jetty-servlet</artifactId>
    <version>11.0.15</version>
</dependency>
```

### 2. Convert Controllers to Servlets
```java
// Before (Spring Boot Controller)
@Controller
public class AuthController {
    @PostMapping("/login")
    public String login(@RequestParam String email, 
                       @RequestParam String password,
                       HttpSession session) {
        // Spring Boot handles everything
    }
}

// After (Plain Java Servlet)
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, 
                         HttpServletResponse response) 
                         throws ServletException, IOException {
        // Manual parameter extraction
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        
        // Manual session management
        HttpSession session = request.getSession();
        
        // Manual response handling
        if (authenticateUser(email, password)) {
            session.setAttribute("currentUser", getUser(email));
            response.sendRedirect("/feed");
        } else {
            response.sendRedirect("/login?error=invalid");
        }
    }
}
```

### 3. Manual Database Setup
```java
// Before (Spring Boot JPA)
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}

// After (Plain Java JDBC)
public class UserRepository {
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/socialnet?useSSL=false&serverTimezone=UTC",
            "root",
            "password"
        );
    }
    
    public Optional<User> findByEmail(String email) {
        String sql = "SELECT * FROM users WHERE email = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return Optional.of(mapResultSetToUser(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }
}
```

### 4. Manual Template Processing
```java
// Before (Spring Boot Thymeleaf)
@Controller
public class FeedController {
    @GetMapping("/feed")
    public String showFeed(Model model) {
        model.addAttribute("posts", postService.getAllPosts());
        return "feed/index"; // Thymeleaf processes this
    }
}

// After (Plain Java)
public class FeedServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, 
                        HttpServletResponse response) 
                        throws ServletException, IOException {
        // Manual template processing
        String template = loadTemplate("feed/index.html");
        List<Post> posts = postService.getAllPosts();
        
        // Manual variable substitution
        template = template.replace("${posts}", formatPosts(posts));
        
        response.setContentType("text/html");
        response.getWriter().write(template);
    }
}
```

## 🛠️ **Implementation Steps**

### Step 1: Create Plain Java Structure
```
src/main/java/com/socialnet/
├── server/
│   ├── SocialNetServer.java
│   └── HttpHandler.java
├── servlet/
│   ├── LoginServlet.java
│   ├── FeedServlet.java
│   ├── ProfileServlet.java
│   └── ...
├── service/
│   ├── UserService.java
│   ├── PostService.java
│   └── ...
├── repository/
│   ├── UserRepository.java
│   ├── PostRepository.java
│   └── ...
└── model/
    ├── User.java
    ├── Post.java
    └── ...
```

### Step 2: Manual Dependency Injection
```java
public class ServiceContainer {
    private static UserService userService;
    private static PostService postService;
    private static UserRepository userRepository;
    
    static {
        // Manual initialization
        userRepository = new UserRepository();
        userService = new UserService(userRepository);
        postService = new PostService(userRepository);
    }
    
    public static UserService getUserService() {
        return userService;
    }
    
    public static PostService getPostService() {
        return postService;
    }
}
```

### Step 3: Manual Session Management
```java
public class SessionManager {
    private static Map<String, User> sessions = new ConcurrentHashMap<>();
    
    public static String createSession(User user) {
        String sessionId = UUID.randomUUID().toString();
        sessions.put(sessionId, user);
        return sessionId;
    }
    
    public static User getUser(String sessionId) {
        return sessions.get(sessionId);
    }
    
    public static void removeSession(String sessionId) {
        sessions.remove(sessionId);
    }
}
```

## 📊 **Comparison**

| Feature | Spring Boot | Plain Java |
|---------|-------------|------------|
| **Setup Time** | 5 minutes | 2-3 hours |
| **Code Lines** | ~2000 | ~4000 |
| **Maintenance** | Easy | Complex |
| **Features** | Full-featured | Manual implementation |
| **Learning Curve** | Low | High |
| **Production Ready** | Yes | Requires testing |

## 🎯 **Recommendations**

### **Don't Remove Spring Boot If:**
- You want quick development
- You need production-ready features
- You're not familiar with web server internals
- You want maintainable code

### **Consider Plain Java If:**
- You need complete control
- You're learning web development
- You have specific performance requirements
- You want to understand the internals

## 🚀 **Quick Alternative: Minimal Spring**

Instead of removing Spring Boot completely, consider using minimal Spring:

```java
// Use Spring Framework without Spring Boot
@Configuration
@EnableWebMvc
@ComponentScan("com.socialnet")
public class WebConfig {
    // Minimal configuration
}

// Manual servlet setup
public class WebInitializer implements WebApplicationInitializer {
    @Override
    public void onStartup(ServletContext container) {
        AnnotationConfigWebApplicationContext context = 
            new AnnotationConfigWebApplicationContext();
        context.register(WebConfig.class);
        
        container.addListener(new ContextLoaderListener(context));
        
        ServletRegistration.Dynamic dispatcher = 
            container.addServlet("dispatcher", new DispatcherServlet(context));
        dispatcher.setLoadOnStartup(1);
        dispatcher.addMapping("/");
    }
}
```

## 📝 **Conclusion**

**Removing Spring Boot is possible but not recommended** because:
1. **Massive refactoring required**
2. **Loss of productivity**
3. **Increased maintenance burden**
4. **Manual implementation of web features**

**Better alternatives:**
1. **Keep Spring Boot** (recommended)
2. **Use minimal Spring** (if you need control)
3. **Use different framework** (if you don't like Spring Boot)

The effort to remove Spring Boot would be better spent on learning how to use it effectively! 🚀
