package com.socialnet.service;

import com.socialnet.model.Message;
import com.socialnet.model.User;
import com.socialnet.repository.MessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MessageService {
    
    @Autowired
    private MessageRepository messageRepository;
    
    public List<Message> getConversation(Long userId1, Long userId2) {
        return messageRepository.findConversation(userId1, userId2);
    }
    
    public List<Message> getUnreadMessagesByReceiver(Long userId) {
        return messageRepository.findUnreadMessagesByReceiver(userId);
    }
    
    public List<Long> getConversationPartners(Long userId) {
        return messageRepository.findConversationPartners(userId);
    }
    
    public Optional<Message> getMessageById(Long id) {
        return messageRepository.findById(id);
    }
    
    public Message sendMessage(User sender, User receiver, String content) {
        Message message = new Message(sender, receiver, content);
        return messageRepository.save(message);
    }
    
    public void markMessagesAsRead(Long receiverId, Long senderId) {
        List<Message> unreadMessages = messageRepository.findUnreadMessagesByReceiver(receiverId);
        for (Message message : unreadMessages) {
            if (message.getSender().getId().equals(senderId)) {
                message.setRead(true);
                messageRepository.save(message);
            }
        }
    }
    
    public long getUnreadMessageCount(Long userId) {
        return messageRepository.findUnreadMessagesByReceiver(userId).size();
    }
    
    public void deleteMessage(Long messageId) {
        messageRepository.deleteById(messageId);
    }
    
    public List<Message> getAllMessages() {
        return messageRepository.findAll();
    }
} 