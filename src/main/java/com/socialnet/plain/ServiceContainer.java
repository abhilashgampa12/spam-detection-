package com.socialnet.plain;

import com.socialnet.repository.UserRepository;
import com.socialnet.service.UserService;
import com.socialnet.service.PostService;
import com.socialnet.service.MessageService;

/**
 * Manual dependency injection container
 * Replaces Spring Boot's automatic dependency injection
 */
public class ServiceContainer {
    
    private static UserService userService;
    private static PostService postService;
    private static MessageService messageService;
    private static UserRepository userRepository;
    
    static {
        // Manual initialization of all services
        initializeServices();
    }
    
    private static void initializeServices() {
        try {
            // Initialize repositories first
            // userRepository = new UserRepository(); // Cannot instantiate interface
            userRepository = null; // Placeholder or use a mock implementation if needed
            
            // Initialize services with their dependencies
            userService = new UserService();
            userService.setUserRepository(userRepository);
            
            postService = new PostService();
            postService.setUserRepository(userRepository);
            
            messageService = new MessageService();
            // MessageService doesn't need UserRepository
            
            System.out.println("ServiceContainer initialized successfully");
        } catch (Exception e) {
            System.err.println("Error initializing ServiceContainer: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // Getter methods for services
    public static UserService getUserService() {
        return userService;
    }
    
    public static PostService getPostService() {
        return postService;
    }
    
    public static MessageService getMessageService() {
        return messageService;
    }
    
    public static UserRepository getUserRepository() {
        return userRepository;
    }
    
    // Method to reinitialize if needed
    public static void reinitialize() {
        initializeServices();
    }
} 