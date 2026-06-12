package com.example.ecommerce_project.service;

import com.example.ecommerce_project.model.ProductRequest;
import com.example.ecommerce_project.model.ServiceResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Locale;

public interface ProductService {

    ServiceResponse CreateOrUpdate(ProductRequest model, Locale locale);

    ServiceResponse ViewProducts(ProductRequest model, Locale locale);

    ServiceResponse DeleteProduct(ProductRequest model, Locale locale);

    ServiceResponse ToggleAvailability(ProductRequest model, Locale locale);

    ServiceResponse UploadImage(Integer id, MultipartFile image, Locale locale);

    ServiceResponse ViewImage(ProductRequest model, Locale locale);

    ServiceResponse DeleteImage(ProductRequest model, Locale locale);


}
