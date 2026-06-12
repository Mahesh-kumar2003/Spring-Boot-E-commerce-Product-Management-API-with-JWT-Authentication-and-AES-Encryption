package com.example.ecommerce_project.daoservice;

import com.example.ecommerce_project.exceptions.CustomSqlException;
import com.example.ecommerce_project.exceptions.ResourceNotFoundException;
import com.example.ecommerce_project.entity.CategoryEntity;
import com.example.ecommerce_project.exceptions.UnExceptedException;
import com.example.ecommerce_project.model.CategoryRequest;
import com.example.ecommerce_project.model.ServiceResponse;
import com.example.ecommerce_project.repository.CategoryRepository;
import com.example.ecommerce_project.repository.ProductRepo;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

// JPA Criteria (for Specification predicates)
import jakarta.persistence.criteria.Predicate;

import java.util.*;

@Service
public class CategoryDaoServiceImpl implements CategoryDaoService {

    private final CategoryRepository categoryRepo;
    private final ProductRepo productRepo;

    public CategoryDaoServiceImpl(CategoryRepository categoryRepo ,ProductRepo productRepo){
        this.categoryRepo=categoryRepo;
        this.productRepo=productRepo;
    }

    @Override
    public ServiceResponse CreateOrUpdate(CategoryRequest model, Locale locale) {
        try {
            // Validation
            if (model.getCategoryName() == null || model.getCategoryName().isEmpty()) {
                throw new ResourceNotFoundException("Category name should not be empty");
            }

            CategoryEntity categoryEntity;

            // Update
            if (model.getId() != null && model.getId() > 0) {
                categoryEntity = categoryRepo.findById(model.getId())
                        .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

                // Check duplicate name excluding current
                if (categoryRepo.existsByCategoryNameAndIdNot(
                        model.getCategoryName(), model.getId())) {
                    throw new ResourceNotFoundException("Category name already exists");
                }
            } else {
                // Create — check duplicate
                if (categoryRepo.existsByCategoryName(model.getCategoryName())) {
                    throw new ResourceNotFoundException("Category already exists");
                }
                categoryEntity = new CategoryEntity();
            }

            categoryEntity.setCategoryName(model.getCategoryName());
            categoryEntity.setDescription(model.getDescription());
            categoryRepo.save(categoryEntity);

            return ServiceResponse.builder()
                    .success(true)
                    .message("Category saved successfully")
                    .response(categoryEntity)
                    .error(null)
                    .build();

        } catch (DataAccessException e) {
            throw new CustomSqlException(e.getMessage());
        } catch (Exception e) {
            throw new UnExceptedException(e.getMessage());
        }
    }

    @Override
    public ServiceResponse ViewCategories(CategoryRequest model, Locale locale) {
        try {
            Specification<CategoryEntity> spec = (root, query, cb) -> {
                List<Predicate> predicates = new ArrayList<>();

                if (model.getId() != null && model.getId() > 0) {
                    predicates.add(cb.equal(root.get("id"), model.getId()));
                }
                if (model.getCategoryName() != null && !model.getCategoryName().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("categoryName")),
                            "%" + model.getCategoryName().toLowerCase() + "%"));
                }
                if (model.getDescription() != null && !model.getDescription().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("description")),
                            "%" + model.getDescription().toLowerCase() + "%"));
                }

                return cb.and(predicates.toArray(new Predicate[0]));
            };

            String sortBy  = (model.getSortBy() != null && !model.getSortBy().isEmpty())
                    ? model.getSortBy() : "id";
            String sortDir = (model.getSortDir() != null && !model.getSortDir().isEmpty())
                    ? model.getSortDir() : "asc";

            Sort sort = sortDir.equalsIgnoreCase("desc")
                    ? Sort.by(sortBy).descending()
                    : Sort.by(sortBy).ascending();

            int page = (model.getPage() != null && model.getPage() >= 0) ? model.getPage() : 0;
            int size = (model.getSize() != null && model.getSize() > 0)  ? model.getSize() : 10;

            Pageable pageable = PageRequest.of(page, size, sort);
            Page<CategoryEntity> categoryPage = categoryRepo.findAll(spec, pageable);

            Map<String, Object> responseMap = new HashMap<>();
            responseMap.put("categories",   categoryPage.getContent());
            responseMap.put("currentPage",  categoryPage.getNumber());
            responseMap.put("totalItems",   categoryPage.getTotalElements());
            responseMap.put("totalPages",   categoryPage.getTotalPages());
            responseMap.put("isLast",       categoryPage.isLast());

            return ServiceResponse.builder()
                    .success(true)
                    .message("Categories fetched successfully")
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
    public ServiceResponse DeleteCategory(CategoryRequest model, Locale locale) {
        try {
            if (model.getId() == null || model.getId() <= 0) {
                throw new ResourceNotFoundException("Category ID should not be empty");
            }

            CategoryEntity categoryEntity = categoryRepo.findById(model.getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

            categoryRepo.delete(categoryEntity);

            return ServiceResponse.builder()
                    .success(true)
                    .message("Category deleted successfully")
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
    public ServiceResponse GetStats(Locale locale) {
        try {
            long totalProducts    = productRepo.count();
            long availableCount   = productRepo.countByAvailableTrue();
            long outOfStockCount  = productRepo.countByAvailableFalse();
            long totalCategories  = categoryRepo.count();
            long totalBrands      = productRepo.countDistinctBrands();

            Map<String, Object> stats = new HashMap<>();
            stats.put("totalProducts",   totalProducts);
            stats.put("available",       availableCount);
            stats.put("outOfStock",      outOfStockCount);
            stats.put("totalCategories", totalCategories);
            stats.put("totalBrands",     totalBrands);

            return ServiceResponse.builder()
                    .success(true)
                    .message("Stats fetched successfully")
                    .response(stats)
                    .error(null)
                    .build();

        } catch (DataAccessException e) {
            throw new CustomSqlException(e.getMessage());
        } catch (Exception e) {
            throw new UnExceptedException(e.getMessage());
        }
    }



}
