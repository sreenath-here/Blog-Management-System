package com.project.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.project.model.Post;

import java.util.*;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
 
  
}
