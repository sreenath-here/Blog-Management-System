package com.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.dto.CategoryDTO;
import com.project.model.Category;
import com.project.repository.CategoryRepository;

@Service
public class CategoryService {
	
	@Autowired
	CategoryRepository catrepo;
	
	public Category create(CategoryDTO category) {
		Category cat=new Category();
		cat.setName(category.getName());
		return catrepo.save(cat);
	}
	public List<Category> getAllCategory() {
		return catrepo.findAll();
	}
	public Category getCategoryById(Long id) {
		return catrepo.findById(id).orElse(null);
	}
	public Category updateCategory(Long id,CategoryDTO category) {
		Category cat=new Category();
		cat.setName(category.getName());
		return catrepo.save(cat);
	}
	public void deleteCategory(Long id) {
		catrepo.deleteById(id);
	}

}
