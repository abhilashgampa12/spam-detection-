package com.socialnet.repository;

import com.socialnet.model.Comment;
import com.socialnet.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByPostOrderByTimestampAsc(Post post);
} 