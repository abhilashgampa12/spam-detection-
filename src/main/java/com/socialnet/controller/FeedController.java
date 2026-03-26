package com.socialnet.controller;

import com.socialnet.model.Post;
import com.socialnet.model.User;
import com.socialnet.service.PostService;
import com.socialnet.service.UserService;
import com.socialnet.model.Comment;
import com.socialnet.service.CommentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.multipart.MultipartFile;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.IOException;

import java.util.List;
import java.util.Optional;

@Controller
public class FeedController {
    
    @Autowired
    private PostService postService;
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private CommentService commentService;
    
    @GetMapping("/feed")
    public String showFeed(HttpSession session, 
                          Model model,
                          @RequestParam(defaultValue = "0") int page,
                          @RequestParam(defaultValue = "10") int size) {
        
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return "redirect:/login";
        }
        
        List<Post> posts = postService.getFeedForUser(currentUser.getId());
        
        model.addAttribute("posts", posts);
        model.addAttribute("currentUser", currentUser);
        // model.addAttribute("currentPage", page);
        // model.addAttribute("totalPages", posts.getTotalPages());
        
        return "feed/index";
    }
    
    @PostMapping("/post/create")
    public String createPost(@RequestParam String content,
                             @RequestParam(value = "imageFile", required = false) MultipartFile imageFile,
                             @RequestParam(value = "videoFile", required = false) MultipartFile videoFile,
                             HttpSession session,
                             RedirectAttributes redirectAttributes) {
        
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return "redirect:/login";
        }
        
        if (content == null || content.trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Post content cannot be empty");
            return "redirect:/feed";
        }
        
        Post post = postService.createPost(currentUser, content.trim());
        
        // Handle image upload
        if (imageFile != null && !imageFile.isEmpty()) {
            try {
                String uploadDir = "uploads/posts/";
                Files.createDirectories(Paths.get(uploadDir));
                String fileName = "post_" + post.getId() + "_" + imageFile.getOriginalFilename();
                Path filePath = Paths.get(uploadDir, fileName);
                imageFile.transferTo(filePath);
                post.setImage("/posts/" + fileName);
                postService.updatePost(post);
            } catch (IOException e) {
                redirectAttributes.addFlashAttribute("error", "Failed to upload post image.");
                return "redirect:/feed";
            }
        }
        // Handle video upload
        if (videoFile != null && !videoFile.isEmpty()) {
            try {
                String uploadDir = "uploads/videos/";
                Files.createDirectories(Paths.get(uploadDir));
                String fileName = "post_" + post.getId() + "_" + videoFile.getOriginalFilename();
                Path filePath = Paths.get(uploadDir, fileName);
                videoFile.transferTo(filePath);
                post.setVideo("/videos/" + fileName);
                postService.updatePost(post);
            } catch (IOException e) {
                redirectAttributes.addFlashAttribute("error", "Failed to upload post video.");
                return "redirect:/feed";
            }
        }
        
        if (post.isSpam()) {
            redirectAttributes.addFlashAttribute("warning", "Your post has been flagged as potential spam and is being reviewed.");
        } else {
            redirectAttributes.addFlashAttribute("success", "Post created successfully!");
        }
        
        return "redirect:/feed";
    }
    
    @PostMapping("/post/{postId}/like")
    @ResponseBody
    public String likePost(@PathVariable Long postId, HttpSession session) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return "error";
        }
        
        boolean success = postService.likePost(postId, currentUser.getId());
        return success ? "success" : "error";
    }
    
    @GetMapping("/post/{postId}")
    public String viewPost(@PathVariable Long postId, 
                          HttpSession session, 
                          Model model) {
        
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return "redirect:/login";
        }
        
        Optional<Post> postOpt = postService.getPostById(postId);
        if (postOpt.isEmpty()) {
            return "redirect:/feed";
        }
        
        Post post = postOpt.get();
        model.addAttribute("post", post);
        model.addAttribute("currentUser", currentUser);
        
        return "feed/post-detail";
    }
    
    @PostMapping("/post/{postId}/delete")
    public String deletePost(@PathVariable Long postId,
                           HttpSession session,
                           RedirectAttributes redirectAttributes) {
        
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return "redirect:/login";
        }
        
        Optional<Post> postOpt = postService.getPostById(postId);
        if (postOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Post not found");
            return "redirect:/feed";
        }
        
        Post post = postOpt.get();
        if (!post.getUser().getId().equals(currentUser.getId())) {
            redirectAttributes.addFlashAttribute("error", "You can only delete your own posts");
            return "redirect:/feed";
        }
        
        postService.deletePost(postId);
        redirectAttributes.addFlashAttribute("success", "Post deleted successfully");
        return "redirect:/feed";
    }

    @PostMapping("/post/{postId}/comment")
    public String addComment(@PathVariable Long postId,
                        @RequestParam String content,
                        HttpSession session,
                        RedirectAttributes redirectAttributes) {
    User currentUser = (User) session.getAttribute("currentUser");
    if (currentUser == null) {
        return "redirect:/login";
    }
    if (content == null || content.trim().isEmpty()) {
        redirectAttributes.addFlashAttribute("error", "Comment cannot be empty");
        return "redirect:/feed";
    }
    commentService.addComment(postId, currentUser.getId(), content);
    redirectAttributes.addFlashAttribute("success", "Comment added successfully!");
    return "redirect:/feed";
}
} 