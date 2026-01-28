package com.beegex.productmgmt.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "products")
public class Product {

    @Id
    private String id;

    private Long productId; // 1, 2, 3...

    @NotBlank(message = "Product name is required")
    @Indexed
    private String name;

    @NotBlank(message = "Category is required")
    @Indexed
    private String category;

    @NotNull(message = "Price is required")
    @Min(value = 0, message = "Price must be positive")
    private Double price;

    @NotNull(message = "Stock is required")
    @Min(value = 0, message = "Stock cannot be negative")
    private Integer stock;

    @NotNull(message = "Status is required")
    @Indexed
    private ProductStatus status;

    @CreatedDate
    private Instant dateAdded;

    @LastModifiedDate
    private Instant lastUpdated;

    public enum ProductStatus {
        ACTIVE,
        INACTIVE
    }
}
