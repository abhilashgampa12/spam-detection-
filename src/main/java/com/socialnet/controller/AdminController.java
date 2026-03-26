package com.socialnet.controller;

import com.socialnet.model.Post;
import com.socialnet.model.User;
import com.socialnet.service.PostService;
import com.socialnet.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class AdminController {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private PostService postService;
    
    @GetMapping("/admin")
    public String showAdminPanel(HttpSession session, Model model) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return "redirect:/login";
        }
        
        // Check if user is admin
        if (!"admin".equals(currentUser.getUsername())) {
            return "redirect:/feed";
        }
        
        // Get statistics
        List<User> allUsers = userService.getAllUsers();
        List<Post> spamPosts = postService.getSpamPosts();
        
        long totalUsers = allUsers.size();
        long totalPosts = postService.getAllPosts(0, Integer.MAX_VALUE).getTotalElements();
        long spamCount = spamPosts.size();
        
        model.addAttribute("currentUser", currentUser);
        model.addAttribute("totalUsers", totalUsers);
        model.addAttribute("totalPosts", totalPosts);
        model.addAttribute("spamCount", spamCount);
        model.addAttribute("recentUsers", allUsers.stream().limit(5).toList());
        model.addAttribute("recentSpam", spamPosts.stream().limit(5).toList());
        
        return "admin/index";
    }
    
    @GetMapping("/admin/users")
    public String manageUsers(HttpSession session, Model model) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null || !"admin".equals(currentUser.getUsername())) {
            return "redirect:/feed";
        }
        
        List<User> allUsers = userService.getAllUsers();
        model.addAttribute("currentUser", currentUser);
        model.addAttribute("users", allUsers);
        
        return "admin/users";
    }
    
    @PostMapping("/admin/users/{userId}/delete")
    public String deleteUser(@PathVariable Long userId,
                            HttpSession session,
                            RedirectAttributes redirectAttributes) {
        
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null || !"admin".equals(currentUser.getUsername())) {
            return "redirect:/feed";
        }
        
        if (currentUser.getId().equals(userId)) {
            redirectAttributes.addFlashAttribute("error", "You cannot delete your own account");
            return "redirect:/admin/users";
        }
        
        userService.deleteUser(userId);
        redirectAttributes.addFlashAttribute("success", "User deleted successfully");
        
        return "redirect:/admin/users";
    }
    
    @GetMapping("/admin/spam")
    public String manageSpam(HttpSession session, Model model) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null || !"admin".equals(currentUser.getUsername())) {
            return "redirect:/feed";
        }
        
        List<Post> spamPosts = postService.getSpamPosts();
        model.addAttribute("currentUser", currentUser);
        model.addAttribute("spamPosts", spamPosts);
        
        return "admin/spam";
    }
    
    @PostMapping("/admin/spam/{postId}/approve")
    public String approveSpamPost(@PathVariable Long postId,
                                 HttpSession session,
                                 RedirectAttributes redirectAttributes) {
        
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null || !"admin".equals(currentUser.getUsername())) {
            return "redirect:/feed";
        }
        
        postService.removeSpamFlag(postId);
        redirectAttributes.addFlashAttribute("success", "Post approved and removed from spam");
        
        return "redirect:/admin/spam";
    }
    
    @PostMapping("/admin/spam/{postId}/delete")
    public String deleteSpamPost(@PathVariable Long postId,
                                HttpSession session,
                                RedirectAttributes redirectAttributes) {
        
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null || !"admin".equals(currentUser.getUsername())) {
            return "redirect:/feed";
        }
        
        postService.deletePost(postId);
        redirectAttributes.addFlashAttribute("success", "Spam post deleted successfully");
        
        return "redirect:/admin/spam";
    }
    
    @PostMapping("/admin/posts/{postId}/mark-spam")
    public String markPostAsSpam(@PathVariable Long postId,
                                HttpSession session,
                                RedirectAttributes redirectAttributes) {
        
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null || !"admin".equals(currentUser.getUsername())) {
            return "redirect:/feed";
        }
        
        postService.markAsSpam(postId);
        redirectAttributes.addFlashAttribute("success", "Post marked as spam");
        
        return "redirect:/feed";
    }
} 