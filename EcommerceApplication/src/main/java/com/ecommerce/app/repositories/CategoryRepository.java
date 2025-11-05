package com.ecommerce.app.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.app.model.Category;

public interface CategoryRepository extends JpaRepository<Category,Long>{

}
