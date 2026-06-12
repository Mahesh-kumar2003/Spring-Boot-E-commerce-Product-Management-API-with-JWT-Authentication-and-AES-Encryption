package com.example.ecommerce_project.model;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.sql.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductRequest {

    private String data;

    private Integer id;
    private String productName;
    private String description;
    private String brand;
    private BigDecimal price;
    private String category;
    private Date releaseDate;
    private Boolean available;
    private Integer quantity;

    // Pagination
    private Integer page = 0;          // default page 0
    private Integer size = 10;         // default page size 10

    // Sorting
    private String sortBy = "id";          // default sort field
    private String sortDir = "asc";        // "asc" or "desc"


}
