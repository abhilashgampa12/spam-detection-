package com.socialnet.service;

import com.socialnet.model.Post;
import com.socialnet.model.User;
import com.socialnet.repository.PostRepository;
import com.socialnet.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class PostService {
    
    @Autowired
    private PostRepository postRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private SpamDetectionService spamDetectionService;
    
    public Page<Post> getAllPosts(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return postRepository.findAllOrderByTimestampDesc(pageable);
    }
    
    public Page<Post> getPostsByUser(Long userId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return postRepository.findByUser_IdOrderByTimestampDesc(userId, pageable);
    }
    
    @Transactional
    public List<Post> getFeedForUser(Long userId) {
        User user = userRepository.findById(userId).orElseThrow();
        // Force initialization of friends collection
        user.getFriends().size();
        List<Long> userIds = user.getFriends().stream().map(User::getId).collect(java.util.stream.Collectors.toList());
        userIds.add(user.getId()); // Include user's own posts
        return postRepository.findByUserIdsOrderByTimestampDesc(userIds, org.springframework.data.domain.Pageable.unpaged()).getContent();
    }
    
    public Optional<Post> getPostById(Long id) {
        return postRepository.findById(id);
    }
    
    public Post createPost(User user, String content) {
        Post post = new Post(user, content);
        
        // Check for spam
        if (spamDetectionService.isSpam(content)) {
            post.setSpam(true);
        }
        
        return postRepository.save(post);
    }
    
    public Post updatePost(Post post) {
        return postRepository.save(post);
    }
    
    public void deletePost(Long id) {
        postRepository.deleteById(id);
    }
    
    public boolean likePost(Long postId, Long userId) {
        Optional<Post> postOpt = postRepository.findById(postId);
        if (postOpt.isEmpty()) {
            return false;
        }
        
        Post post = postOpt.get();
        if (post.isLikedBy(userId)) {
            post.removeLike(userId);
        } else {
            post.addLike(userId);
        }
        
        postRepository.save(post);
        return true;
    }
    
    public List<Post> getSpamPosts() {
        return postRepository.findByIsSpamTrue();
    }
    
    public void markAsSpam(Long postId) {
        Optional<Post> postOpt = postRepository.findById(postId);
        if (postOpt.isPresent()) {
            Post post = postOpt.get();
            post.setSpam(true);
            postRepository.save(post);
        }
    }
    
    public void removeSpamFlag(Long postId) {
        Optional<Post> postOpt = postRepository.findById(postId);
        if (postOpt.isPresent()) {
            Post post = postOpt.get();
            post.setSpam(false);
            postRepository.save(post);
        }
    }

    public void setUserRepository(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
} 