package com.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.model.Category;

import java.util.*;
 
@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

}
 
