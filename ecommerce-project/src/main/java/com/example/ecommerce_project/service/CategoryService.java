package com.example.ecommerce_project.service;


import com.example.ecommerce_project.model.CategoryRequest;
import com.example.ecommerce_project.model.ServiceResponse;

import java.util.Locale;

public interface CategoryService {

    ServiceResponse CreateOrUpdate(CategoryRequest model, Locale locale);

    ServiceResponse ViewCategories(CategoryRequest model, Locale locale);

    ServiceResponse DeleteCategory(CategoryRequest model, Locale locale);

    ServiceResponse GetStats(Locale locale);

}
