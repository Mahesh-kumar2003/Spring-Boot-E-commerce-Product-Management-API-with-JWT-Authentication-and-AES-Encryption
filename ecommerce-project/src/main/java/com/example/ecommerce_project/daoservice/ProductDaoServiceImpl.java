package com.example.ecommerce_project.daoservice;

import com.example.ecommerce_project.entity.ProductEntity;
import com.example.ecommerce_project.exceptions.CustomSqlException;
import com.example.ecommerce_project.exceptions.ResourceNotFoundException;
import com.example.ecommerce_project.exceptions.UnExceptedException;
import com.example.ecommerce_project.model.ProductRequest;
import com.example.ecommerce_project.model.ServiceResponse;
import com.example.ecommerce_project.repository.CategoryRepository;
import com.example.ecommerce_project.repository.ProductRepo;

// Spring DAO Exception
import org.springframework.dao.DataAccessException;

// JPA Criteria (for Specification predicates)
import jakarta.persistence.criteria.Predicate;

// Spring Data JPA — Pagination & Sorting
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.*;


@Service
public class ProductDaoServiceImpl implements ProductDaoService {

    private final ProductRepo productRepo;

    public ProductDaoServiceImpl(ProductRepo productRepo, CategoryRepository categoryRepo){
        this.productRepo=productRepo;
    }

    @Override
    public ServiceResponse CreateOrUpdate(ProductRequest model, Locale locale) {
        try{

            // Validations
            if(Objects.isNull(model.getProductName())
                    || model.getProductName().isEmpty()){
                throw new ResourceNotFoundException("Product Name Should not be empty");
            }

            if(Objects.isNull(model.getBrand())
                    || model.getBrand().isEmpty()){
                throw new ResourceNotFoundException("Brand should not be empty");
            }

            if(Objects.isNull(model.getCategory())
                    || model.getCategory().isEmpty()){
                throw new ResourceNotFoundException("Category Should not be empty");
            }

            if(Objects.isNull(model.getPrice())
                    || model.getPrice().compareTo(BigDecimal.ZERO) <= 0){
                throw new ResourceNotFoundException("Price should be greater than zero");
            }

            if(productRepo.existsByProductNameAndBrand(model.getProductName(), model.getBrand())){
                throw new ResourceNotFoundException("Product already exist");
            }

            ProductEntity productEntity;

            // Create or Update
            if(!Objects.isNull(model.getId()) && model.getId() > 0){
                productEntity = productRepo.findById(model.getId())
                        .orElseThrow(() -> new ResourceNotFoundException("Product Not Found"));
            }else {
                productEntity = new ProductEntity();
            }

            // Set values
            productEntity.setProductName(model.getProductName());
            productEntity.setDescription(model.getDescription());
            productEntity.setBrand(model.getBrand());
            productEntity.setPrice(model.getPrice());
            productEntity.setCategory(model.getCategory());
            productEntity.setReleaseDate(model.getReleaseDate());
            productEntity.setAvailable(model.getAvailable());
            productEntity.setQuantity(model.getQuantity());

            // Save
            productRepo.save(productEntity);

            // Response
            return ServiceResponse.builder()
                    .success(true)
                    .message("Product saved successfully")
                    .response(productEntity)
                    .error(null)
                    .build();

        }catch (DataAccessException e){
            throw new CustomSqlException(e.getMessage());
        }catch (Exception e){
            throw new UnExceptedException(e.getMessage());
        }
    }

    @Override
    public ServiceResponse ViewProducts(ProductRequest model, Locale locale){
        try{

            // Build dynamic filter
            Specification<ProductEntity> spec = (root, query, cb) -> {
                List<Predicate> predicates = new ArrayList<>();

                if (model.getId() != null && model.getId() > 0) {
                    predicates.add(cb.equal(root.get("id"), model.getId()));
                }
                if (model.getProductName() != null && !model.getProductName().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("productName")),
                            "%" + model.getProductName().toLowerCase() + "%"));
                }
                if (model.getBrand() != null && !model.getBrand().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("brand")),
                            "%" + model.getBrand().toLowerCase() + "%"));
                }
                if (model.getCategory() != null && !model.getCategory().isEmpty()) {
                    predicates.add(cb.equal(cb.lower(root.get("category")),
                            model.getCategory().toLowerCase()));
                }
                if (model.getPrice() != null && model.getPrice().compareTo(BigDecimal.ZERO) > 0) {
                    predicates.add(cb.equal(root.get("price"), model.getPrice()));
                }
                if (model.getDescription() != null && !model.getDescription().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("description")),
                            "%" + model.getDescription().toLowerCase() + "%"));
                }
                if (model.getReleaseDate() != null) {
                    predicates.add(cb.equal(root.get("releaseDate"), model.getReleaseDate()));
                }
                if (model.getQuantity()!= null && model.getQuantity() > 0) {
                    predicates.add(cb.equal(root.get("quantity"), model.getQuantity()));
                }

                return cb.and(predicates.toArray(new Predicate[0]));
            };

            // Sorting
            String sortBy  = (model.getSortBy() != null && !model.getSortBy().isEmpty())
                    ? model.getSortBy() : "id";
            String sortDir = (model.getSortDir() != null && !model.getSortDir().isEmpty())
                    ? model.getSortDir() : "asc";

            Sort sort = sortDir.equalsIgnoreCase("desc")
                    ? Sort.by(sortBy).descending()
                    : Sort.by(sortBy).ascending();

            // Pagination
            int page = (model.getPage() != null && model.getPage() >= 0) ? model.getPage() : 0;
            int size = (model.getSize() != null && model.getSize() > 0)  ? model.getSize() : 10;

            Pageable pageable = PageRequest.of(page, size, sort);

            // Fetch
            Page<ProductEntity> productPage = productRepo.findAll(spec, pageable);

            // Build response map
            Map<String, Object> responseMap = new HashMap<>();
            responseMap.put("products",     productPage.getContent());
            responseMap.put("currentPage",  productPage.getNumber());
            responseMap.put("totalItems",   productPage.getTotalElements());
            responseMap.put("totalPages",   productPage.getTotalPages());
            responseMap.put("isLast",       productPage.isLast());

            return ServiceResponse.builder()
                    .success(true)
                    .message("Products fetched successfully")
                    .response(responseMap)
                    .error(null)
                    .build();

        } catch (DataAccessException e) {
            throw new CustomSqlException(e.getMessage());
        } catch (Exception e) {
            throw new UnExceptedException(e.getMessage());
        }
    }

    @Override
    public ServiceResponse DeleteProduct(ProductRequest model, Locale locale) {
        try {

            // Validation
            if (model.getId() == null || model.getId() <= 0) {
                throw new ResourceNotFoundException("Product ID should not be empty");
            }

            // Check exists
            ProductEntity productEntity = productRepo.findById(model.getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product Not Found"));

            // Delete
            productRepo.delete(productEntity);

            return ServiceResponse.builder()
                    .success(true)
                    .message("Product deleted successfully")
                    .response(null)
                    .error(null)
                    .build();

        } catch (DataAccessException e) {
            throw new CustomSqlException(e.getMessage());
        } catch (Exception e) {
            throw new UnExceptedException(e.getMessage());
        }
    }

    @Override
    public ServiceResponse ToggleAvailability(ProductRequest model, Locale locale) {
        try {
            // Validation
            if (model.getId() == null || model.getId() <= 0) {
                throw new ResourceNotFoundException("Product ID should not be empty");
            }

            // Check exists
            ProductEntity productEntity = productRepo.findById(model.getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product Not Found"));

            // Toggle
            productEntity.setAvailable(!productEntity.getAvailable());
            productRepo.save(productEntity);

            return ServiceResponse.builder()
                    .success(true)
                    .message(productEntity.getAvailable()
                            ? "Product marked as available"
                            : "Product marked as unavailable")
                    .response(productEntity)
                    .error(null)
                    .build();

        } catch (DataAccessException e) {
            throw new CustomSqlException(e.getMessage());
        } catch (Exception e) {
            throw new UnExceptedException(e.getMessage());
        }
    }

    @Override
    public ServiceResponse UploadImage(Integer id, MultipartFile image, Locale locale) {
        try {
            // Validation
            if (id == null || id <= 0) {
                throw new ResourceNotFoundException("Product ID should not be empty");
            }
            if (image == null || image.isEmpty()) {
                throw new ResourceNotFoundException("Image should not be empty");
            }

            // Validate image type
            String contentType = image.getContentType();
            if (contentType == null || !List.of("image/jpeg", "image/png", "image/webp")
                    .contains(contentType)) {
                throw new ResourceNotFoundException("Only JPEG, PNG, WEBP images are allowed");
            }

            // Check product exists
            ProductEntity productEntity = productRepo.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Product Not Found"));

            // Save image
            productEntity.setImageData(image.getBytes());
            productEntity.setImageType(image.getContentType());
            productRepo.save(productEntity);

            return ServiceResponse.builder()
                    .success(true)
                    .message("Image uploaded successfully")
                    .response(null)
                    .error(null)
                    .build();

        } catch (DataAccessException e) {
            throw new CustomSqlException(e.getMessage());
        } catch (Exception e) {
            throw new UnExceptedException(e.getMessage());
        }
    }

    @Override
    public ServiceResponse ViewImage(ProductRequest model, Locale locale) {
        try {
            // Validation
            if (model.getId() == null || model.getId() <= 0) {
                throw new ResourceNotFoundException("Product ID should not be empty");
            }

            // Check exists
            ProductEntity productEntity = productRepo.findById(model.getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product Not Found"));

            // Check image exists
            if (productEntity.getImageData() == null) {
                throw new ResourceNotFoundException("No image found for this product");
            }

            // Build response map with both image and mimeType
            Map<String, Object> responseMap = new HashMap<>();
            responseMap.put("imageData", productEntity.getImageData());
            responseMap.put("imageType", productEntity.getImageType());

            return ServiceResponse.builder()
                    .success(true)
                    .message("Image fetched successfully")
                    .response(responseMap)
                    .error(null)
                    .build();

        } catch (DataAccessException e) {
            throw new CustomSqlException(e.getMessage());
        } catch (Exception e) {
            throw new UnExceptedException(e.getMessage());
        }
    }

    @Override
    public ServiceResponse DeleteImage(ProductRequest model, Locale locale) {
        try {
            // Validation
            if (model.getId() == null || model.getId() <= 0) {
                throw new ResourceNotFoundException("Product ID should not be empty");
            }

            // Check exists
            ProductEntity productEntity = productRepo.findById(model.getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product Not Found"));

            // Check image exists
            if (productEntity.getImageData() == null) {
                throw new ResourceNotFoundException("No image found for this product");
            }

            // Delete image
            productEntity.setImageData(null);
            productEntity.setImageType(null);
            productRepo.save(productEntity);

            return ServiceResponse.builder()
                    .success(true)
                    .message("Image deleted successfully")
                    .response(null)
                    .error(null)
                    .build();

        } catch (DataAccessException e) {
            throw new CustomSqlException(e.getMessage());
        } catch (Exception e) {
            throw new UnExceptedException(e.getMessage());
        }
    }


}

