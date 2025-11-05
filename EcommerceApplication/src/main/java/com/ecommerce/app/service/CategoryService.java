package com.ecommerce.app.service;

import java.util.List;

import com.ecommerce.app.model.Category;

//So I'm making use of an interface to promote loose coupling and modularity in my code base.
//So having separate interface for service and is separate implementation of that service is beneficial
public interface CategoryService {
	
	List<Category> getAllCategories();
	String createCategory(Category category);
	String deleteCategory(Long id);
	Category updateCategory(Category category, Long categoryId);
	
	

}
