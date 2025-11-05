package com.ecommerce.app.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.ecommerce.app.model.Category;
import com.ecommerce.app.service.CategoryService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/public")
public class CategoryController {
    
    private CategoryService categoryService;
    
   // created a constructor here, expecting that will inject by spring in runtime, for that @sevice annotation added in service class
    public CategoryController(CategoryService categoryService) {
		this.categoryService = categoryService;
	}

    //Now we are doing a constructor injection over here.
    //if i use filed injection then we can remove the constructor and 
    // use @autowired annotataion
    
    
	@GetMapping("/categories")
    public ResponseEntity<List<Category>> getAllCategories() {
		List<Category> categories = categoryService.getAllCategories();
        return new ResponseEntity<>(categories,HttpStatus.OK);
    }

	
	// in category class we added NotBlank annotn for categoryName, so while adding @valid annotation here form the incoming rqst itself it chekc whether it is blank or not
    @PostMapping("/categories")
    public ResponseEntity<String> createCategory(@Valid @RequestBody Category category) {
        String status= categoryService.createCategory(category);
        return new ResponseEntity<>(status,HttpStatus.OK);
    }
    
    @DeleteMapping("/categories/{id}")
    public ResponseEntity<String> deleteCategory(@PathVariable Long id) {
    	try {
			String status = categoryService.deleteCategory(id);
			return new ResponseEntity<>(status,HttpStatus.OK);
		} catch (ResponseStatusException e) {
			return new ResponseEntity<>(e.getReason(),e.getStatusCode());
		}
        
    }
    
    @PutMapping("/categories/{categoryId}")
    public ResponseEntity<String> updateCategory(@RequestBody Category category,
                                                 @PathVariable Long categoryId){
        try{
            Category savedCategory = categoryService.updateCategory(category, categoryId);
            return new ResponseEntity<>("Category with category id: " + categoryId, HttpStatus.OK);
        } catch (ResponseStatusException e){
            return new ResponseEntity<>(e.getReason(), e.getStatusCode());
        }
    }
}
