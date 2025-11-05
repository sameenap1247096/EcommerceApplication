package com.ecommerce.app.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.ecommerce.app.model.Category;
import com.ecommerce.app.repositories.CategoryRepository;

@Service // this will tell spring that you need to manage this particular component as a
			// bean and you need to inject it over here. So during runtime this
			// automatically will be injected.
public class CategoryServiceImplementation implements CategoryService {
	private List<Category> categories = new ArrayList<>();
	private Long nextId = 1L;

	@Autowired
	private CategoryRepository categoryRepo;

	@Override
	public List<Category> getAllCategories() {
		// TODO Auto-generated method stub
		return categoryRepo.findAll();
	}

	@Override
	public String createCategory(Category category) {
		category.setCategoryId(nextId++);
		categoryRepo.save(category);
		return "Category Added Successfully";

	}

	@Override
	public String deleteCategory(Long id) {

	/*	List<Category> categories = categoryRepo.findAll();
		Category category = categories.stream() // convert category list to a stream
				.filter(c -> c.getCategoryId().equals(id)) // iterate and find match
				.findFirst()
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category ID not found")); // find
																												// first
																												// match
																												// and
																												// assign
																												// it to
																												// category.

		// using ResponseStatusException we can send status code and msg in response
		categoryRepo.delete(category);
		return "Category Removed Successfully";*/
		
		Category category = categoryRepo.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Resource not found"));
	
		categoryRepo.delete(category);
		return "Category Removed Successfully";
	}

	@Override
	public Category updateCategory(Category category, Long categoryId) {

		Category savedCategory = categoryRepo.findById(categoryId)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Resource not found"));

		category.setCategoryId(categoryId);
		savedCategory = categoryRepo.save(category);
		return savedCategory;
	}

}
