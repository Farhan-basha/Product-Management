package com.beegex.productmgmt.controller;

import com.beegex.productmgmt.dto.ProductDTO;
import com.beegex.productmgmt.dto.ProductStatsDTO;
import com.beegex.productmgmt.dto.WeeklyReportDTO;
import com.beegex.productmgmt.model.Product;
import com.beegex.productmgmt.model.Product.ProductStatus;
import com.beegex.productmgmt.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Tag(name = "Product Management", description = "APIs for managing products")
public class ProductController {

    private final ProductService productService;

    @Operation(summary = "Create a new product")
    @PostMapping
    public ResponseEntity<ProductDTO> createProduct(@Valid @RequestBody ProductDTO productDTO) {
        log.info("REST request to create product: {}", productDTO.getName());
        ProductDTO createdProduct = productService.createProduct(productDTO);
        return new ResponseEntity<>(createdProduct, HttpStatus.CREATED);
    }

//    @PostMapping
//    public Product createProduct(@RequestBody Product product) {
//        return productService.createProduct(product);
//    }


    @Operation(summary = "Create multiple products")
    @PostMapping("/bulk")
    public ResponseEntity<List<ProductDTO>> createBulkProducts(@Valid @RequestBody List<ProductDTO> productDTOs) {
        log.info("REST request to create {} products", productDTOs.size());
        List<ProductDTO> createdProducts = productService.createBulkProducts(productDTOs);
        return new ResponseEntity<>(createdProducts, HttpStatus.CREATED);
    }

    @Operation(summary = "Update an existing product")
    @PutMapping("/{id}")
    public ResponseEntity<ProductDTO> updateProduct(
            @PathVariable String id,
            @Valid @RequestBody ProductDTO productDTO) {
        log.info("REST request to update product: {}", id);
        ProductDTO updatedProduct = productService.updateProduct(id, productDTO);
        return ResponseEntity.ok(updatedProduct);
    }

    @Operation(summary = "Delete a product")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable String id) {
        log.info("REST request to delete product: {}", id);
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Get product by ID")
    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable String id) {
        log.info("REST request to get product: {}", id);
        ProductDTO product = productService.getProductById(id);
        return ResponseEntity.ok(product);
    }

    @Operation(summary = "Get all products")
    @GetMapping
    public ResponseEntity<List<ProductDTO>> getAllProducts() {
        log.info("REST request to get all products");
        List<ProductDTO> products = productService.getAllProducts();
        return ResponseEntity.ok(products);
    }

    @Operation(summary = "Get products by status")
    @GetMapping("/status/{status}")
    public ResponseEntity<List<ProductDTO>> getProductsByStatus(@PathVariable ProductStatus status) {
        log.info("REST request to get products by status: {}", status);
        List<ProductDTO> products = productService.getProductsByStatus(status);
        return ResponseEntity.ok(products);
    }

    @Operation(summary = "Get products by category")
    @GetMapping("/category/{category}")
    public ResponseEntity<List<ProductDTO>> getProductsByCategory(@PathVariable String category) {
        log.info("REST request to get products by category: {}", category);
        List<ProductDTO> products = productService.getProductsByCategory(category);
        return ResponseEntity.ok(products);
    }

    @Operation(summary = "Search products by name")
    @GetMapping("/search")
    public ResponseEntity<List<ProductDTO>> searchProducts(@RequestParam String name) {
        log.info("REST request to search products by name: {}", name);
        List<ProductDTO> products = productService.searchProductsByName(name);
        return ResponseEntity.ok(products);
    }

    @Operation(summary = "Get products by category and status")
    @GetMapping("/filter")
    public ResponseEntity<List<ProductDTO>> getProductsByCategoryAndStatus(
            @RequestParam String category,
            @RequestParam ProductStatus status) {
        log.info("REST request to get products by category: {} and status: {}", category, status);
        List<ProductDTO> products = productService.getProductsByCategoryAndStatus(category, status);
        return ResponseEntity.ok(products);
    }

    @Operation(summary = "Get low stock products")
    @GetMapping("/low-stock")
    public ResponseEntity<List<ProductDTO>> getLowStockProducts(
            @RequestParam(defaultValue = "5") Integer threshold) {
        log.info("REST request to get low stock products with threshold: {}", threshold);
        List<ProductDTO> products = productService.getLowStockProducts(threshold);
        return ResponseEntity.ok(products);
    }

    @Operation(summary = "Get out of stock products")
    @GetMapping("/out-of-stock")
    public ResponseEntity<List<ProductDTO>> getOutOfStockProducts() {
        log.info("REST request to get out of stock products");
        List<ProductDTO> products = productService.getOutOfStockProducts();
        return ResponseEntity.ok(products);
    }

    @Operation(summary = "Get products by price range")
    @GetMapping("/price-range")
    public ResponseEntity<List<ProductDTO>> getProductsByPriceRange(
            @RequestParam Double minPrice,
            @RequestParam Double maxPrice) {
        log.info("REST request to get products by price range: {} - {}", minPrice, maxPrice);
        List<ProductDTO> products = productService.getProductsByPriceRange(minPrice, maxPrice);
        return ResponseEntity.ok(products);
    }

    @Operation(summary = "Get product statistics")
    @GetMapping("/statistics")
    public ResponseEntity<ProductStatsDTO> getProductStatistics() {
        log.info("REST request to get product statistics");
        ProductStatsDTO stats = productService.getProductStatistics();
        return ResponseEntity.ok(stats);
    }

    @Operation(summary = "Get weekly financial report")
    @GetMapping("/weekly-report")
    public ResponseEntity<WeeklyReportDTO> getWeeklyReport() {
        log.info("REST request to get weekly report");
        WeeklyReportDTO report = productService.getWeeklyReport();
        return ResponseEntity.ok(report);
    }
}
