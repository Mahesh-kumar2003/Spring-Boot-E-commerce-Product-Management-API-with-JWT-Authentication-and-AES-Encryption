package com.example.ecommerce_project.controller;


import com.example.ecommerce_project.exceptions.CustomException;
import com.example.ecommerce_project.exceptions.CustomSqlException;
import com.example.ecommerce_project.exceptions.UnExceptedException;
import com.example.ecommerce_project.model.CategoryRequest;
import com.example.ecommerce_project.model.ServiceResponse;
import com.example.ecommerce_project.repository.CategoryRepository;
import com.example.ecommerce_project.service.CategoryService;
import org.springframework.dao.DataAccessException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Locale;

@RestController
@RequestMapping("/api/category")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService){
        this.categoryService=categoryService;
    }

    @PostMapping("/add")
    public ResponseEntity<ServiceResponse> CreateOrUpdate(@RequestBody CategoryRequest model, Locale locale) {
        try {
            return ResponseEntity.ok(categoryService.CreateOrUpdate(model, locale));
        } catch (CustomException e) {
            throw new CustomException(e.getMessage());
        } catch (DataAccessException e) {
            throw new CustomSqlException(e.getMessage());
        } catch (Exception e) {
            throw new UnExceptedException(e.getMessage());
        }
    }

    @PostMapping("/view")
    public ResponseEntity<ServiceResponse> ViewCategories(
            @RequestBody CategoryRequest model, Locale locale) {
        try {
            return ResponseEntity.ok(categoryService.ViewCategories(model, locale));
        } catch (CustomException e) {
            throw new CustomException(e.getMessage());
        } catch (DataAccessException e) {
            throw new CustomSqlException(e.getMessage());
        } catch (Exception e) {
            throw new UnExceptedException(e.getMessage());
        }
    }

    @PostMapping("/delete")
    public ResponseEntity<ServiceResponse> DeleteCategory(
            @RequestBody CategoryRequest model, Locale locale) {
        try {
            return ResponseEntity.ok(categoryService.DeleteCategory(model, locale));
        } catch (CustomException e) {
            throw new CustomException(e.getMessage());
        } catch (DataAccessException e) {
            throw new CustomSqlException(e.getMessage());
        } catch (Exception e) {
            throw new UnExceptedException(e.getMessage());
        }
    }

    @PostMapping("/dashboard/stats")
    public ResponseEntity<ServiceResponse> GetStats(Locale locale) {
        try {
            return ResponseEntity.ok(categoryService.GetStats(locale));
        } catch (CustomException e) {
            throw new CustomException(e.getMessage());
        } catch (DataAccessException e) {
            throw new CustomSqlException(e.getMessage());
        } catch (Exception e) {
            throw new UnExceptedException(e.getMessage());
        }
    }

}
