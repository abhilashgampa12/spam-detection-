package com.socialnet.plain;

import com.socialnet.model.User;
import com.socialnet.service.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Optional;

/**
 * Plain Java Servlet version of AuthController
 * This shows how Spring Boot controllers would look as servlets
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    
    private UserService userService;
    
    @Override
    public void init() throws ServletException {
        // Manual dependency injection
        userService = ServiceContainer.getUserService();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Show login form
        String html = loadTemplate("auth/login.html");
        response.setContentType("text/html");
        response.getWriter().write(html);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Manual parameter extraction (Spring Boot does this automatically)
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        
        // Manual validation
        if (email == null || password == null || email.trim().isEmpty() || password.trim().isEmpty()) {
            response.sendRedirect("/login?error=missing_fields");
            return;
        }
        
        // Manual user lookup
        Optional<User> userOpt = userService.getUserByEmail(email);
        if (userOpt.isEmpty()) {
            response.sendRedirect("/login?error=invalid_credentials");
            return;
        }
        
        User user = userOpt.get();
        
        // Manual password comparison (Spring Boot had BCrypt)
        if (!password.equals(user.getPassword())) {
            response.sendRedirect("/login?error=invalid_credentials");
            return;
        }
        
        // Manual session management
        HttpSession session = request.getSession();
        session.setAttribute("currentUser", user);
        
        // Manual redirect
        response.sendRedirect("/feed");
    }
    
    /**
     * Manual template loading (Spring Boot + Thymeleaf does this automatically)
     */
    private String loadTemplate(String templatePath) {
        try {
            // Load template from resources
            java.io.InputStream is = getServletContext()
                .getResourceAsStream("/WEB-INF/templates/" + templatePath);
            if (is == null) {
                return "<html><body><h1>Template not found: " + templatePath + "</h1></body></html>";
            }
            
            java.util.Scanner scanner = new java.util.Scanner(is).useDelimiter("\\A");
            String template = scanner.hasNext() ? scanner.next() : "";
            scanner.close();
            is.close();
            
            return template;
        } catch (Exception e) {
            return "<html><body><h1>Error loading template: " + e.getMessage() + "</h1></body></html>";
        }
    }
} 