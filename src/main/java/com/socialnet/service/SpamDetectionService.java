package com.socialnet.service;

import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

@Service
public class SpamDetectionService {
    
    private static final List<String> SPAM_KEYWORDS = Arrays.asList(
        "buy now", "click here", "free money", "make money fast", "work from home",
        "earn money", "get rich quick", "investment opportunity", "lottery winner",
        "viagra", "casino", "poker", "bitcoin investment", "crypto investment"
    );
    
    private static final List<Pattern> SPAM_PATTERNS = Arrays.asList(
        Pattern.compile("\\b[A-Z]{5,}\\b"), // ALL CAPS words
        Pattern.compile("\\b\\w{1,2}\\s+\\w{1,2}\\s+\\w{1,2}\\b"), // Very short words repeated
        Pattern.compile("\\b\\w{20,}\\b"), // Very long words
        Pattern.compile("\\d{10,}"), // Long numbers
        Pattern.compile("\\b\\w+\\s+\\w+\\s+\\w+\\s+\\w+\\s+\\w+\\b") // Repetitive patterns
    );
    
    public boolean isSpam(String content) {
        if (content == null || content.trim().isEmpty()) {
            return false;
        }
        
        String lowerContent = content.toLowerCase();
        
        // Check for spam keywords
        for (String keyword : SPAM_KEYWORDS) {
            if (lowerContent.contains(keyword)) {
                return true;
            }
        }
        
        // Check for spam patterns
        for (Pattern pattern : SPAM_PATTERNS) {
            if (pattern.matcher(content).find()) {
                return true;
            }
        }
        
        // Check for excessive punctuation
        if (countPunctuation(content) > content.length() * 0.3) {
            return true;
        }
        
        // Check for excessive repetition
        if (hasExcessiveRepetition(content)) {
            return true;
        }
        
        return false;
    }
    
    private int countPunctuation(String text) {
        int count = 0;
        for (char c : text.toCharArray()) {
            if ("!@#$%^&*()_+-=[]{}|;':\",./<>?".indexOf(c) != -1) {
                count++;
            }
        }
        return count;
    }
    
    private boolean hasExcessiveRepetition(String text) {
        String[] words = text.toLowerCase().split("\\s+");
        if (words.length < 3) return false;
        
        for (int i = 0; i < words.length - 2; i++) {
            if (words[i].equals(words[i + 1]) && words[i].equals(words[i + 2])) {
                return true;
            }
        }
        
        return false;
    }
} 