package com.socialnet.service;

import com.socialnet.model.Comment;
import com.socialnet.model.Post;
import com.socialnet.model.User;
import com.socialnet.repository.CommentRepository;
import com.socialnet.repository.PostRepository;
import com.socialnet.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CommentService {
    @Autowired
    private CommentRepository commentRepository;
    @Autowired
    private PostRepository postRepository;
    @Autowired
    private UserRepository userRepository;

    public Comment addComment(Long postId, Long userId, String content) {
        Optional<Post> postOpt = postRepository.findById(postId);
        Optional<User> userOpt = userRepository.findById(userId);
        if (postOpt.isPresent() && userOpt.isPresent() && content != null && !content.trim().isEmpty()) {
            Comment comment = new Comment(userOpt.get(), postOpt.get(), content.trim());
            return commentRepository.save(comment);
        }
        return null;
    }

    public List<Comment> getCommentsForPost(Long postId) {
        Optional<Post> postOpt = postRepository.findById(postId);
        return postOpt.map(post -> commentRepository.findByPostOrderByTimestampAsc(post)).orElse(List.of());
    }
} 