package com.beegex.productmgmt.service;

import com.beegex.productmgmt.dto.ProductDTO;
import com.beegex.productmgmt.dto.ProductStatsDTO;
import com.beegex.productmgmt.dto.WeeklyReportDTO;
import com.beegex.productmgmt.model.Product;
import com.beegex.productmgmt.model.Product.ProductStatus;

import java.util.List;

public interface ProductService {
    
    // CRUD Operations
    ProductDTO createProduct(ProductDTO productDTO);
    ProductDTO updateProduct(String id, ProductDTO productDTO);
    void deleteProduct(String id);
    ProductDTO getProductById(String id);
    List<ProductDTO> getAllProducts();
    
    // Filter Operations
    List<ProductDTO> getProductsByStatus(ProductStatus status);
    List<ProductDTO> getProductsByCategory(String category);
    List<ProductDTO> searchProductsByName(String name);
    List<ProductDTO> getProductsByCategoryAndStatus(String category, ProductStatus status);
    List<ProductDTO> getLowStockProducts(Integer threshold);
    List<ProductDTO> getOutOfStockProducts();
    List<ProductDTO> getProductsByPriceRange(Double minPrice, Double maxPrice);
    
    // Statistics
    ProductStatsDTO getProductStatistics();
    
    // Weekly Report
    WeeklyReportDTO getWeeklyReport();
    
    // Bulk Operations
    List<ProductDTO> createBulkProducts(List<ProductDTO> productDTOs);

    //sequence number generation
    Product createProduct(Product product);

}
