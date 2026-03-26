package com.socialnet.repository;

import com.socialnet.model.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
    Page<Post> findByUser_IdOrderByTimestampDesc(Long userId, Pageable pageable);
    
    @Query("SELECT p FROM Post p WHERE p.user.id IN :userIds ORDER BY p.timestamp DESC")
    Page<Post> findByUserIdsOrderByTimestampDesc(@Param("userIds") List<Long> userIds, Pageable pageable);
    
    List<Post> findByIsSpamTrue();
    
    @Query("SELECT p FROM Post p ORDER BY p.timestamp DESC")
    Page<Post> findAllOrderByTimestampDesc(Pageable pageable);
    
    @Query("SELECT p FROM Post p WHERE p.isSpam = true ORDER BY p.timestamp DESC")
    List<Post> findSpamPosts();
} 