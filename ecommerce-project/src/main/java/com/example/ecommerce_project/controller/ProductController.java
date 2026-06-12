package com.example.ecommerce_project.controller;


import com.example.ecommerce_project.exceptions.CustomException;
import com.example.ecommerce_project.exceptions.CustomSqlException;
import com.example.ecommerce_project.exceptions.UnExceptedException;
import com.example.ecommerce_project.model.ProductRequest;
import com.example.ecommerce_project.model.ServiceResponse;
import com.example.ecommerce_project.service.ProductService;
import org.springframework.dao.DataAccessException;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Locale;
import java.util.Map;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService){
        this.productService=productService;
    }

    @PostMapping("/add")
    public ResponseEntity<ServiceResponse> CreateOrUpdate(@RequestBody ProductRequest model, Locale locale){
        try{
            return ResponseEntity.ok(productService.CreateOrUpdate(model,locale));
        }catch(CustomException e){
            throw new CustomException(e.getMessage());
        }catch(DataAccessException e){
            throw new CustomSqlException(e.getMessage());
        }catch(Exception e){
            throw new UnExceptedException(e.getMessage());
        }
    }

    @PostMapping("/view")
    public ResponseEntity<ServiceResponse> ViewProducts(@RequestBody ProductRequest model, Locale locale){
        try{
            return ResponseEntity.ok(productService.ViewProducts(model,locale));
        }catch(CustomException e){
            throw new CustomException(e.getMessage());
        }catch(DataAccessException e){
            throw new CustomSqlException(e.getMessage());
        }catch(Exception e){
            throw new UnExceptedException(e.getMessage());
        }
    }

    @PostMapping("/delete")
    public ResponseEntity<ServiceResponse> DeleteProduct(@RequestBody ProductRequest model, Locale locale) {
        try {
            return ResponseEntity.ok(productService.DeleteProduct(model, locale));
        } catch (CustomException e) {
            throw new CustomException(e.getMessage());
        } catch (DataAccessException e) {
            throw new CustomSqlException(e.getMessage());
        } catch (Exception e) {
            throw new UnExceptedException(e.getMessage());
        }
    }

    @PostMapping("/status")
    public ResponseEntity<ServiceResponse> ToggleAvailability(@RequestBody ProductRequest model, Locale locale) {
        try {
            return ResponseEntity.ok(productService.ToggleAvailability(model, locale));
        } catch (CustomException e) {
            throw new CustomException(e.getMessage());
        } catch (DataAccessException e) {
            throw new CustomSqlException(e.getMessage());
        } catch (Exception e) {
            throw new UnExceptedException(e.getMessage());
        }
    }

    @PostMapping(value = "/image/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ServiceResponse> UploadImage(
            @RequestPart("id") String id,
            @RequestPart("image") MultipartFile image,
            Locale locale) {
        try {
            return ResponseEntity.ok(productService.UploadImage(Integer.parseInt(id.trim()), image, locale));
        } catch (CustomException e) {
            throw new CustomException(e.getMessage());
        } catch (DataAccessException e) {
            throw new CustomSqlException(e.getMessage());
        } catch (Exception e) {
            throw new UnExceptedException(e.getMessage());
        }
    }

    @PostMapping("/image/view")
    public ResponseEntity<?> ViewImage(@RequestBody ProductRequest model, Locale locale) {
        try {
            ServiceResponse serviceResponse = productService.ViewImage(model, locale);

            // Extract from response map
            Map<String, Object> responseMap = (Map<String, Object>) serviceResponse.getResponse();
            byte[] imageData = (byte[]) responseMap.get("imageData");
            String imageType = (String) responseMap.get("imageType");

            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(imageType))
                    .body(imageData);

        } catch (CustomException e) {
            throw new CustomException(e.getMessage());
        } catch (DataAccessException e) {
            throw new CustomSqlException(e.getMessage());
        } catch (Exception e) {
            throw new UnExceptedException(e.getMessage());
        }
    }

    @PostMapping("/image/delete")
    public ResponseEntity<ServiceResponse> DeleteImage(@RequestBody ProductRequest model, Locale locale) {
        try {
            return ResponseEntity.ok(productService.DeleteImage(model, locale));
        } catch (CustomException e) {
            throw new CustomException(e.getMessage());
        } catch (DataAccessException e) {
            throw new CustomSqlException(e.getMessage());
        } catch (Exception e) {
            throw new UnExceptedException(e.getMessage());
        }
    }


}
