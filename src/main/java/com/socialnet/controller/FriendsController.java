package com.socialnet.controller;

import com.socialnet.model.User;
import com.socialnet.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class FriendsController {
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/friends")
    public String showFriends(HttpSession session, Model model) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return "redirect:/login";
        }
        
        // Get fresh user data
        User user = userService.getUserById(currentUser.getId()).orElse(currentUser);
        
        // Get friends
        List<User> friends = user.getFriends();
        
        // Get friend requests as User objects
        List<User> friendRequestUsers = userService.getUsersByIds(user.getFriendRequests());
        // Get sent requests as User objects
        List<User> sentRequestUsers = userService.getUsersByIds(user.getSentRequests());
        
        // Get all users for discovery
        List<User> allUsers = userService.getAllUsers();
        List<User> discoverUsers = allUsers.stream()
            .filter(u -> !u.getId().equals(user.getId()) &&
                        !user.getFriends().contains(u) &&
                        !user.getFriendRequests().contains(u.getId()) &&
                        !user.getSentRequests().contains(u.getId()))
            .toList();
        
        model.addAttribute("currentUser", user);
        model.addAttribute("friends", friends);
        model.addAttribute("friendRequests", friendRequestUsers);
        model.addAttribute("sentRequests", sentRequestUsers);
        model.addAttribute("discoverUsers", discoverUsers);
        
        return "friends/index";
    }
    
    @PostMapping("/friends/request/{userId}")
    public String sendFriendRequest(@PathVariable Long userId,
                                   HttpSession session,
                                   RedirectAttributes redirectAttributes) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return "redirect:/login";
        }
        User managedCurrentUser = userService.getUserById(currentUser.getId()).orElse(null);
        if (managedCurrentUser == null) {
            redirectAttributes.addFlashAttribute("error", "User not found");
            return "redirect:/friends";
        }
        User targetUser = userService.getUserById(userId).orElse(null);
        if (targetUser == null) {
            redirectAttributes.addFlashAttribute("error", "User not found");
            return "redirect:/friends";
        }
        boolean success = userService.sendFriendRequest(managedCurrentUser, targetUser);
        if (success) {
            redirectAttributes.addFlashAttribute("success", "Friend request sent successfully!");
        } else {
            redirectAttributes.addFlashAttribute("error", "Unable to send friend request");
        }
        return "redirect:/friends";
    }
    
    @PostMapping("/friends/accept/{userId}")
    public String acceptFriendRequest(@PathVariable Long userId,
                                     HttpSession session,
                                     RedirectAttributes redirectAttributes) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return "redirect:/login";
        }
        User managedCurrentUser = userService.getUserById(currentUser.getId()).orElse(null);
        if (managedCurrentUser == null) {
            redirectAttributes.addFlashAttribute("error", "User not found");
            return "redirect:/friends";
        }
        boolean success = userService.acceptFriendRequest(managedCurrentUser, userId);
        if (success) {
            redirectAttributes.addFlashAttribute("success", "Friend request accepted!");
        } else {
            redirectAttributes.addFlashAttribute("error", "Unable to accept friend request");
        }
        return "redirect:/friends";
    }
    
    @PostMapping("/friends/reject/{userId}")
    public String rejectFriendRequest(@PathVariable Long userId,
                                     HttpSession session,
                                     RedirectAttributes redirectAttributes) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return "redirect:/login";
        }
        User managedCurrentUser = userService.getUserById(currentUser.getId()).orElse(null);
        if (managedCurrentUser == null) {
            redirectAttributes.addFlashAttribute("error", "User not found");
            return "redirect:/friends";
        }
        boolean success = userService.rejectFriendRequest(managedCurrentUser, userId);
        if (success) {
            redirectAttributes.addFlashAttribute("success", "Friend request rejected");
        } else {
            redirectAttributes.addFlashAttribute("error", "Unable to reject friend request");
        }
        return "redirect:/friends";
    }
    
    @PostMapping("/friends/remove/{userId}")
    public String removeFriend(@PathVariable Long userId,
                              HttpSession session,
                              RedirectAttributes redirectAttributes) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return "redirect:/login";
        }
        User managedCurrentUser = userService.getUserById(currentUser.getId()).orElse(null);
        if (managedCurrentUser == null) {
            redirectAttributes.addFlashAttribute("error", "User not found");
            return "redirect:/friends";
        }
        boolean success = userService.removeFriend(managedCurrentUser, userId);
        if (success) {
            redirectAttributes.addFlashAttribute("success", "Friend removed successfully");
        } else {
            redirectAttributes.addFlashAttribute("error", "Unable to remove friend");
        }
        return "redirect:/friends";
    }
} 