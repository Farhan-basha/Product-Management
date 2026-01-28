package com.beegex.productmgmt.repository;

import com.beegex.productmgmt.model.Product;
import com.beegex.productmgmt.model.Product.ProductStatus;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

@Repository
public interface ProductRepository extends MongoRepository<Product, String> {

    // Find by status
    List<Product> findByStatus(ProductStatus status);

    // Find by category
    List<Product> findByCategory(String category);

    // Find by category and status
    List<Product> findByCategoryAndStatus(String category, ProductStatus status);

    // Search by name (case-insensitive)
    List<Product> findByNameContainingIgnoreCase(String name);

    // Find low stock products (stock <= threshold)
    List<Product> findByStockLessThanEqual(Integer threshold);

    // Find out of stock products
    List<Product> findByStock(Integer stock);

    // Find products added between dates
    List<Product> findByDateAddedBetween(Instant startDate, Instant endDate);

    // Count by status
    long countByStatus(ProductStatus status);

    // Count low stock
    long countByStockLessThanEqual(Integer threshold);

    // Custom query: Find products by price range
    @Query("{ 'price': { $gte: ?0, $lte: ?1 } }")
    List<Product> findByPriceRange(Double minPrice, Double maxPrice);

    // Custom query: Get all distinct categories
    @Query(value = "{}", fields = "{ 'category': 1 }")
    List<Product> findDistinctCategories();
}
