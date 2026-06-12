package com.example.ecommerce_project.repository;

import com.example.ecommerce_project.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends JpaRepository<ProductEntity, Integer>, JpaSpecificationExecutor<ProductEntity> {

    boolean existsByProductNameAndBrand(String productName, String brand);

    long countByAvailableTrue();
    long countByAvailableFalse();

    @Query("SELECT COUNT(DISTINCT p.brand) FROM ProductEntity p")
    long countDistinctBrands();
}
