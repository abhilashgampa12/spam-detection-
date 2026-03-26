package com.socialnet.config;

import com.socialnet.model.Post;
import com.socialnet.model.User;
import com.socialnet.repository.PostRepository;
import com.socialnet.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;

import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PostRepository postRepository;
    

    
    @Override
    public void run(String... args) throws Exception {
        // Only initialize if no users exist
        if (userRepository.count() == 0) {
            initializeDemoData();
        }
    }
    
    private void initializeDemoData() {
        // Create demo users
        User admin = new User();
        admin.setUsername("admin");
        admin.setEmail("admin@demo.com");
        admin.setPassword("admin123");
        admin.setFullName("Admin User");
        admin.setAvatar("https://images.pexels.com/photos/1239291/pexels-photo-1239291.jpeg?auto=compress&cs=tinysrgb&w=150&h=150&fit=crop");
        admin.setBio("System administrator");
        admin.setCreatedAt(LocalDateTime.now());
        admin = userRepository.save(admin);
        
        User john = new User();
        john.setUsername("johnuser");
        john.setEmail("user@demo.com");
        john.setPassword("user123");
        john.setFullName("John Smith");
        john.setAvatar("https://images.pexels.com/photos/220453/pexels-photo-220453.jpeg?auto=compress&cs=tinysrgb&w=150&h=150&fit=crop");
        john.setBio("Love connecting with people and sharing experiences!");
        john.setCreatedAt(LocalDateTime.now());
        john = userRepository.save(john);
        
        User sarah = new User();
        sarah.setUsername("sarahjones");
        sarah.setEmail("sarah@demo.com");
        sarah.setPassword("sarah123");
        sarah.setFullName("Sarah Jones");
        sarah.setAvatar("https://images.pexels.com/photos/774909/pexels-photo-774909.jpeg?auto=compress&cs=tinysrgb&w=150&h=150&fit=crop");
        sarah.setBio("Photographer and travel enthusiast 📸✈️");
        sarah.setCreatedAt(LocalDateTime.now());
        sarah = userRepository.save(sarah);
        
        // Create demo posts
        Post post1 = new Post();
        post1.setUser(admin);
        post1.setContent("Welcome to SocialNet! This is a demo social networking platform built with Spring Boot and Thymeleaf.");
        post1.setTimestamp(LocalDateTime.now().minusHours(2));
        postRepository.save(post1);
        
        Post post2 = new Post();
        post2.setUser(john);
        post2.setContent("Just joined this amazing social network! Looking forward to connecting with everyone here.");
        post2.setTimestamp(LocalDateTime.now().minusHours(1));
        postRepository.save(post2);
        
        Post post3 = new Post();
        post3.setUser(sarah);
        post3.setContent("Beautiful sunset from my latest photography session! 📸 #photography #sunset #nature");
        post3.setTimestamp(LocalDateTime.now().minusMinutes(30));
        postRepository.save(post3);
        
        Post post4 = new Post();
        post4.setUser(john);
        post4.setContent("Had an amazing day at the park today! The weather was perfect for a picnic with friends.");
        post4.setTimestamp(LocalDateTime.now().minusMinutes(15));
        postRepository.save(post4);
        
        // Add some likes
        post1.getLikes().add(john.getId());
        post1.getLikes().add(sarah.getId());
        postRepository.save(post1);
        
        post2.getLikes().add(admin.getId());
        postRepository.save(post2);
        
        post3.getLikes().add(admin.getId());
        post3.getLikes().add(john.getId());
        postRepository.save(post3);
        
        // Add friend relationships
        admin.getFriends().add(john);
        admin.getFriends().add(sarah);
        john.getFriends().add(admin);
        sarah.getFriends().add(admin);
        
        userRepository.save(admin);
        userRepository.save(john);
        userRepository.save(sarah);
        
        System.out.println("Demo data initialized successfully!");
        System.out.println("Demo accounts:");
        System.out.println("Admin: admin@demo.com / admin123");
        System.out.println("User: user@demo.com / user123");
        System.out.println("Sarah: sarah@demo.com / sarah123");
    }
} 