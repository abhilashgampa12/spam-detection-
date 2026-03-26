package com.socialnet.controller;

import com.socialnet.model.Message;
import com.socialnet.model.User;
import com.socialnet.service.MessageService;
import com.socialnet.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class MessagesController {
    
    @Autowired
    private MessageService messageService;
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/messages")
    public String showMessages(HttpSession session, Model model) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return "redirect:/login";
        }
        
        // Get fresh user data
        User user = userService.getUserById(currentUser.getId()).orElse(currentUser);
        
        // Get friends for messaging
        List<User> friends = user.getFriends();
        
        // Get conversation partners
        List<Long> conversationPartners = messageService.getConversationPartners(user.getId());
        List<User> partners = userService.getUsersByIds(conversationPartners);
        
        // Get unread message count
        long unreadCount = messageService.getUnreadMessageCount(user.getId());
        
        model.addAttribute("currentUser", user);
        model.addAttribute("friends", friends);
        model.addAttribute("conversationPartners", partners);
        model.addAttribute("unreadCount", unreadCount);
        
        return "messages/index";
    }
    
    @GetMapping("/messages/{userId}")
    public String showConversation(@PathVariable Long userId,
                                  HttpSession session,
                                  Model model) {
        
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return "redirect:/login";
        }
        User managedCurrentUser = userService.getUserById(currentUser.getId()).orElse(null);
        if (managedCurrentUser == null) {
            return "redirect:/messages";
        }
        
        User otherUser = userService.getUserById(userId).orElse(null);
        if (otherUser == null) {
            return "redirect:/messages";
        }
        
        // Get conversation messages
        List<Message> messages = messageService.getConversation(managedCurrentUser.getId(), userId);
        
        // Mark messages as read
        messageService.markMessagesAsRead(managedCurrentUser.getId(), userId);
        
        model.addAttribute("currentUser", managedCurrentUser);
        model.addAttribute("otherUser", otherUser);
        model.addAttribute("messages", messages);
        
        return "messages/conversation";
    }
    
    @PostMapping("/messages/send")
    public String sendMessage(@RequestParam Long receiverId,
                             @RequestParam String content,
                             HttpSession session,
                             RedirectAttributes redirectAttributes) {
        
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return "redirect:/login";
        }
        User managedCurrentUser = userService.getUserById(currentUser.getId()).orElse(null);
        if (managedCurrentUser == null) {
            redirectAttributes.addFlashAttribute("error", "User not found");
            return "redirect:/messages";
        }
        
        if (content == null || content.trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Message cannot be empty");
            return "redirect:/messages/" + receiverId;
        }
        
        User receiver = userService.getUserById(receiverId).orElse(null);
        if (receiver == null) {
            redirectAttributes.addFlashAttribute("error", "User not found");
            return "redirect:/messages";
        }
        
        // Check if they are friends
        if (!managedCurrentUser.getFriends().contains(receiver)) {
            redirectAttributes.addFlashAttribute("error", "You can only message your friends");
            return "redirect:/messages";
        }
        
        Message message = messageService.sendMessage(managedCurrentUser, receiver, content.trim());
        
        redirectAttributes.addFlashAttribute("success", "Message sent successfully!");
        return "redirect:/messages/" + receiverId;
    }
    
    @PostMapping("/messages/delete/{messageId}")
    public String deleteMessage(@PathVariable Long messageId,
                               HttpSession session,
                               RedirectAttributes redirectAttributes) {
        
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return "redirect:/login";
        }
        
        Message message = messageService.getMessageById(messageId).orElse(null);
        if (message == null) {
            redirectAttributes.addFlashAttribute("error", "Message not found");
            return "redirect:/messages";
        }
        
        // Only sender can delete message
        if (!message.getSender().getId().equals(currentUser.getId())) {
            redirectAttributes.addFlashAttribute("error", "You can only delete your own messages");
            return "redirect:/messages/" + message.getReceiver().getId();
        }
        
        messageService.deleteMessage(messageId);
        redirectAttributes.addFlashAttribute("success", "Message deleted successfully");
        
        return "redirect:/messages/" + message.getReceiver().getId();
    }
} 