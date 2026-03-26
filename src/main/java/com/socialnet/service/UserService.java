package com.socialnet.service;

import com.socialnet.model.User;
import com.socialnet.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    public Optional<User> getUserById(Long id) {
        return userRepository.findByIdWithFriends(id);
    }
    
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }
    
    public Optional<User> getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }
    
    public User createUser(User user) {
        // Store password as plain text (no encoding)
        return userRepository.save(user);
    }
    
    public User updateUser(User user) {
        return userRepository.save(user);
    }
    
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
    
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }
    
    public boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }
    
    public List<User> getUsersByIds(List<Long> userIds) {
        return userRepository.findAllById(userIds);
    }
    
    public boolean sendFriendRequest(User sender, User receiver) {
        if (sender.getId().equals(receiver.getId())) {
            return false; // Can't send request to yourself
        }
        
        // Check if already friends
        if (sender.getFriends().contains(receiver)) {
            return false; // Already friends
        }
        
        if (sender.getSentRequests().contains(receiver.getId())) {
            return false; // Request already sent
        }
        
        sender.getSentRequests().add(receiver.getId());
        receiver.getFriendRequests().add(sender.getId());
        
        userRepository.save(sender);
        userRepository.save(receiver);
        
        return true;
    }
    
    public boolean acceptFriendRequest(User user, Long requesterId) {
        if (!user.getFriendRequests().contains(requesterId)) {
            return false; // No request from this user
        }
        
        Optional<User> requester = userRepository.findById(requesterId);
        if (requester.isEmpty()) {
            return false;
        }
        
        // Remove from requests
        user.getFriendRequests().remove(requesterId);
        requester.get().getSentRequests().remove(user.getId());
        
        // Add to friends
        user.getFriends().add(requester.get());
        requester.get().getFriends().add(user);
        
        userRepository.save(user);
        userRepository.save(requester.get());
        
        return true;
    }
    
    public boolean rejectFriendRequest(User user, Long requesterId) {
        if (!user.getFriendRequests().contains(requesterId)) {
            return false;
        }
        
        Optional<User> requester = userRepository.findById(requesterId);
        if (requester.isPresent()) {
            requester.get().getSentRequests().remove(user.getId());
            userRepository.save(requester.get());
        }
        
        user.getFriendRequests().remove(requesterId);
        userRepository.save(user);
        
        return true;
    }
    
    public boolean removeFriend(User user, Long friendId) {
        Optional<User> friend = userRepository.findById(friendId);
        if (friend.isEmpty() || !user.getFriends().contains(friend.get())) {
            return false;
        }
        
        friend.get().getFriends().remove(user);
        userRepository.save(friend.get());
        
        user.getFriends().remove(friend.get());
        userRepository.save(user);
        
        return true;
    }

    public void setUserRepository(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
} 