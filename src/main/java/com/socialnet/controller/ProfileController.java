package com.socialnet.controller;

import com.socialnet.model.User;
import com.socialnet.service.UserService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.multipart.MultipartFile;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

@Controller
public class ProfileController {
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/profile")
    public String showProfile(HttpSession session, Model model) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return "redirect:/login";
        }
        
        // Get fresh user data from database
        User user = userService.getUserById(currentUser.getId()).orElse(currentUser);
        model.addAttribute("user", user);
        model.addAttribute("currentUser", user);
        
        return "profile/index";
    }
    
    @PostMapping("/profile/update")
    public String updateProfile(@Valid @ModelAttribute User user,
                               BindingResult result,
                               HttpSession session,
                               RedirectAttributes redirectAttributes,
                               @RequestParam(value = "avatarFile", required = false) MultipartFile avatarFile) {
        
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return "redirect:/login";
        }
        
        if (result.hasErrors()) {
            return "profile/index";
        }
        
        // Update only allowed fields
        User existingUser = userService.getUserById(currentUser.getId()).orElse(currentUser);
        existingUser.setFullName(user.getFullName());
        existingUser.setBio(user.getBio());
        // Handle avatar file upload
        if (avatarFile != null && !avatarFile.isEmpty()) {
            try {
                BufferedImage image = ImageIO.read(avatarFile.getInputStream());
                if (image != null) {
                    int width = image.getWidth();
                    int height = image.getHeight();
                    if (width > 1024 || height > 1024) {
                        redirectAttributes.addFlashAttribute("error", "Image dimensions must be 1024x1024 or less.");
                        return "redirect:/profile";
                    }
                }
                String uploadDir = "uploads/avatars/";
                Files.createDirectories(Paths.get(uploadDir));
                String fileName = "user_" + existingUser.getId() + "_" + avatarFile.getOriginalFilename();
                Path filePath = Paths.get(uploadDir, fileName);
                avatarFile.transferTo(filePath);
                // Set the avatar URL relative to static
                existingUser.setAvatar("/avatars/" + fileName);
            } catch (IOException e) {
                redirectAttributes.addFlashAttribute("error", "Failed to upload profile picture.");
                return "redirect:/profile";
            }
        }
        userService.updateUser(existingUser);
        
        // Update session
        session.setAttribute("currentUser", existingUser);
        
        redirectAttributes.addFlashAttribute("success", "Profile updated successfully!");
        return "redirect:/profile";
    }
    
    @GetMapping("/profile/{userId}")
    public String viewUserProfile(@PathVariable Long userId,
                                 HttpSession session,
                                 Model model,
                                 RedirectAttributes redirectAttributes) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return "redirect:/login";
        }
        User managedCurrentUser = userService.getUserById(currentUser.getId()).orElse(null);
        if (managedCurrentUser == null) {
            redirectAttributes.addFlashAttribute("error", "User not found");
            return "redirect:/feed";
        }
        User profileUser = userService.getUserById(userId).orElse(null);
        if (profileUser == null) {
            redirectAttributes.addFlashAttribute("error", "User not found");
            return "redirect:/feed";
        }
        model.addAttribute("profileUser", profileUser);
        model.addAttribute("currentUser", managedCurrentUser);
        model.addAttribute("isFriend", managedCurrentUser.getFriends().contains(profileUser));
        model.addAttribute("hasRequestSent", managedCurrentUser.getSentRequests().contains(userId));
        model.addAttribute("hasRequestReceived", managedCurrentUser.getFriendRequests().contains(userId));
        return "profile/view";
    }
} 