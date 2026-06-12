package com.example.ecommerce_project.daoservice;

import com.example.ecommerce_project.model.ProductRequest;
import com.example.ecommerce_project.model.ServiceResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.Locale;

public interface ProductDaoService {

    ServiceResponse CreateOrUpdate(ProductRequest model, Locale locale);

    ServiceResponse ViewProducts(ProductRequest model, Locale locale);

    ServiceResponse DeleteProduct(ProductRequest model, Locale locale);

    ServiceResponse ToggleAvailability(ProductRequest model, Locale locale);

    ServiceResponse UploadImage(Integer id , MultipartFile image, Locale locale);

    ServiceResponse ViewImage(ProductRequest model, Locale locale);

    ServiceResponse DeleteImage(ProductRequest model, Locale locale);


}
