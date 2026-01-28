package com.beegex.productmgmt.service.impl;

import com.beegex.productmgmt.dto.ProductDTO;
import com.beegex.productmgmt.dto.ProductStatsDTO;
import com.beegex.productmgmt.dto.WeeklyReportDTO;
import com.beegex.productmgmt.exception.ResourceNotFoundException;
import com.beegex.productmgmt.model.Product;
import com.beegex.productmgmt.model.Product.ProductStatus;
import com.beegex.productmgmt.repository.ProductRepository;
import com.beegex.productmgmt.service.ProductService;
import com.beegex.productmgmt.service.SequenceGeneratorService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;

    @Autowired
    private SequenceGeneratorService sequenceGeneratorService;

    @Override
    public Product createProduct(Product product) {
        product.setProductId(
                sequenceGeneratorService.generateSequence("product_sequence")
        );
        return productRepository.save(product);
    }



//    @Override
//    @Transactional
//    public ProductDTO createProduct(ProductDTO productDTO) {
//        log.info("Creating new product: {}", productDTO.getName());
//        Product product = modelMapper.map(productDTO, Product.class);
//        product.setId(null); // Ensure new ID is generated
//        Product savedProduct = productRepository.save(product);
//        return modelMapper.map(savedProduct, ProductDTO.class);
//    }
@Override
@Transactional
public ProductDTO createProduct(ProductDTO productDTO) {

    log.info("Creating new product: {}", productDTO.getName());

    // DTO → Entity
    Product product = modelMapper.map(productDTO, Product.class);

    // Ensure MongoDB generates _id
    product.setId(null);

    // 🔥 Generate sequential productId (1,2,3...)
    product.setProductId(
            sequenceGeneratorService.generateSequence("product_sequence")
    );

    // Save to MongoDB
    Product savedProduct = productRepository.save(product);

    // Entity → DTO
    return modelMapper.map(savedProduct, ProductDTO.class);
}


    @Override
    @Transactional
    public ProductDTO updateProduct(String id, ProductDTO productDTO) {
        log.info("Updating product with id: {}", id);
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));

        existingProduct.setName(productDTO.getName());
        existingProduct.setCategory(productDTO.getCategory());
        existingProduct.setPrice(productDTO.getPrice());
        existingProduct.setStock(productDTO.getStock());
        existingProduct.setStatus(productDTO.getStatus());

        Product updatedProduct = productRepository.save(existingProduct);
        return modelMapper.map(updatedProduct, ProductDTO.class);
    }

    @Override
    @Transactional
    public void deleteProduct(String id) {
        log.info("Deleting product with id: {}", id);
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Product not found with id: " + id);
        }
        productRepository.deleteById(id);
    }

    @Override
    public ProductDTO getProductById(String id) {
        log.info("Fetching product with id: {}", id);
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        return modelMapper.map(product, ProductDTO.class);
    }

    @Override
    public List<ProductDTO> getAllProducts() {
        log.info("Fetching all products");
        return productRepository.findAll().stream()
                .map(product -> modelMapper.map(product, ProductDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductDTO> getProductsByStatus(ProductStatus status) {
        log.info("Fetching products by status: {}", status);
        return productRepository.findByStatus(status).stream()
                .map(product -> modelMapper.map(product, ProductDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductDTO> getProductsByCategory(String category) {
        log.info("Fetching products by category: {}", category);
        return productRepository.findByCategory(category).stream()
                .map(product -> modelMapper.map(product, ProductDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductDTO> searchProductsByName(String name) {
        log.info("Searching products by name: {}", name);
        return productRepository.findByNameContainingIgnoreCase(name).stream()
                .map(product -> modelMapper.map(product, ProductDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductDTO> getProductsByCategoryAndStatus(String category, ProductStatus status) {
        log.info("Fetching products by category: {} and status: {}", category, status);
        return productRepository.findByCategoryAndStatus(category, status).stream()
                .map(product -> modelMapper.map(product, ProductDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductDTO> getLowStockProducts(Integer threshold) {
        log.info("Fetching low stock products with threshold: {}", threshold);
        return productRepository.findByStockLessThanEqual(threshold).stream()
                .filter(product -> product.getStock() > 0)
                .map(product -> modelMapper.map(product, ProductDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductDTO> getOutOfStockProducts() {
        log.info("Fetching out of stock products");
        return productRepository.findByStock(0).stream()
                .map(product -> modelMapper.map(product, ProductDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductDTO> getProductsByPriceRange(Double minPrice, Double maxPrice) {
        log.info("Fetching products by price range: {} - {}", minPrice, maxPrice);
        return productRepository.findByPriceRange(minPrice, maxPrice).stream()
                .map(product -> modelMapper.map(product, ProductDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public ProductStatsDTO getProductStatistics() {
        log.info("Calculating product statistics");
        List<Product> allProducts = productRepository.findAll();
        
        ProductStatsDTO stats = new ProductStatsDTO();
        stats.setTotalProducts((long) allProducts.size());
        stats.setActiveProducts(productRepository.countByStatus(ProductStatus.ACTIVE));
        stats.setInactiveProducts(productRepository.countByStatus(ProductStatus.INACTIVE));
        stats.setLowStock(productRepository.countByStockLessThanEqual(5));
        stats.setOutOfStock((long) productRepository.findByStock(0).size());
        stats.setWellStocked(allProducts.stream().filter(p -> p.getStock() > 5).count());
        
        // Financial stats
        double totalValue = allProducts.stream()
                .mapToDouble(p -> p.getPrice() * p.getStock())
                .sum();
        stats.setTotalValue(totalValue);
        
        double avgPrice = allProducts.isEmpty() ? 0 : 
                allProducts.stream().mapToDouble(Product::getPrice).average().orElse(0);
        stats.setAveragePrice(avgPrice);
        
        double revenuePotential = allProducts.stream()
                .filter(p -> p.getStatus() == ProductStatus.ACTIVE)
                .mapToDouble(p -> p.getPrice() * p.getStock())
                .sum();
        stats.setTotalRevenuePotential(revenuePotential);
        
        // Category stats
        Set<String> categories = allProducts.stream()
                .map(Product::getCategory)
                .collect(Collectors.toSet());
        stats.setTotalCategories((long) categories.size());
        
        Map<String, Long> categoryBreakdown = allProducts.stream()
                .collect(Collectors.groupingBy(Product::getCategory, Collectors.counting()));
        stats.setCategoryBreakdown(categoryBreakdown);
        
        // Stock stats
        long totalStockUnits = allProducts.stream().mapToLong(Product::getStock).sum();
        stats.setTotalStockUnits(totalStockUnits);
        
        long avgStockPerProduct = allProducts.isEmpty() ? 0 :
                totalStockUnits / allProducts.size();
        stats.setAverageStockPerProduct(avgStockPerProduct);
        
        return stats;
    }

    @Override
    public WeeklyReportDTO getWeeklyReport() {
        log.info("Generating weekly report");
        
        WeeklyReportDTO report = new WeeklyReportDTO();
        
        // Current week
        WeeklyReportDTO.WeeklyData currentWeek = getWeeklyData(0);
        report.setCurrentWeek(currentWeek);
        
        // Last week
        WeeklyReportDTO.WeeklyData lastWeek = getWeeklyData(1);
        report.setLastWeek(lastWeek);
        
        // Comparison
        WeeklyReportDTO.WeeklyComparison comparison = calculateWeeklyComparison(currentWeek, lastWeek);
        report.setComparison(comparison);
        
        // Last 4 weeks trend
        List<WeeklyReportDTO.WeeklyTrend> trends = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            trends.add(getWeeklyTrend(i));
        }
        report.setLast4Weeks(trends);
        
        return report;
    }

    @Override
    @Transactional
    public List<ProductDTO> createBulkProducts(List<ProductDTO> productDTOs) {
        log.info("Creating bulk products: {} items", productDTOs.size());
        List<Product> products = productDTOs.stream()
                .map(dto -> modelMapper.map(dto, Product.class))
                .peek(product -> product.setId(null))
                .collect(Collectors.toList());
        
        List<Product> savedProducts = productRepository.saveAll(products);
        return savedProducts.stream()
                .map(product -> modelMapper.map(product, ProductDTO.class))
                .collect(Collectors.toList());
    }

    // Helper methods for weekly report
    private WeeklyReportDTO.WeeklyData getWeeklyData(int weeksAgo) {
        Map<String, Instant> weekRange = getWeekRange(weeksAgo);
        Instant start = weekRange.get("start");
        Instant end = weekRange.get("end");
        
        List<Product> weekProducts = productRepository.findByDateAddedBetween(start, end);
        
        WeeklyReportDTO.WeeklyData data = new WeeklyReportDTO.WeeklyData();
        data.setProductsAdded((long) weekProducts.size());
        data.setTotalValue(weekProducts.stream().mapToDouble(p -> p.getPrice() * p.getStock()).sum());
        data.setAvgPrice(weekProducts.isEmpty() ? 0.0 : 
                weekProducts.stream().mapToDouble(Product::getPrice).average().orElse(0));
        data.setTotalStock((long) weekProducts.stream().mapToInt(Product::getStock).sum());
        data.setCategories((long) weekProducts.stream().map(Product::getCategory).distinct().count());
        data.setStartDate(start);
        data.setEndDate(end);
        
        return data;
    }

    private WeeklyReportDTO.WeeklyComparison calculateWeeklyComparison(
            WeeklyReportDTO.WeeklyData current, WeeklyReportDTO.WeeklyData last) {
        
        WeeklyReportDTO.WeeklyComparison comparison = new WeeklyReportDTO.WeeklyComparison();
        comparison.setProductsChange(calculatePercentageChange(current.getProductsAdded(), last.getProductsAdded()));
        comparison.setValueChange(calculatePercentageChange(current.getTotalValue(), last.getTotalValue()));
        comparison.setAvgPriceChange(calculatePercentageChange(current.getAvgPrice(), last.getAvgPrice()));
        comparison.setStockChange(calculatePercentageChange(current.getTotalStock(), last.getTotalStock()));
        
        return comparison;
    }

    private WeeklyReportDTO.WeeklyTrend getWeeklyTrend(int weeksAgo) {
        Map<String, Instant> weekRange = getWeekRange(weeksAgo);
        Instant start = weekRange.get("start");
        Instant end = weekRange.get("end");
        
        List<Product> weekProducts = productRepository.findByDateAddedBetween(start, end);
        
        String weekLabel = weeksAgo == 0 ? "This Week" :
                          weeksAgo == 1 ? "Last Week" :
                          weeksAgo + " Weeks Ago";
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd");
        ZonedDateTime startDate = start.atZone(ZoneId.systemDefault());
        ZonedDateTime endDate = end.atZone(ZoneId.systemDefault());
        
        WeeklyReportDTO.WeeklyTrend trend = new WeeklyReportDTO.WeeklyTrend();
        trend.setWeek(weekLabel);
        trend.setProductsAdded((long) weekProducts.size());
        trend.setTotalValue(weekProducts.stream().mapToDouble(p -> p.getPrice() * p.getStock()).sum());
        trend.setStartDate(startDate.format(formatter));
        trend.setEndDate(endDate.format(formatter));
        
        return trend;
    }

    private Map<String, Instant> getWeekRange(int weeksAgo) {
        ZonedDateTime now = ZonedDateTime.now(ZoneId.systemDefault());
        ZonedDateTime startOfWeek = now.with(DayOfWeek.SUNDAY)
                .minusWeeks(weeksAgo)
                .truncatedTo(ChronoUnit.DAYS);
        ZonedDateTime endOfWeek = startOfWeek.plusDays(6)
                .withHour(23).withMinute(59).withSecond(59);
        
        Map<String, Instant> range = new HashMap<>();
        range.put("start", startOfWeek.toInstant());
        range.put("end", endOfWeek.toInstant());
        return range;
    }

    private Double calculatePercentageChange(Number current, Number previous) {
        double curr = current.doubleValue();
        double prev = previous.doubleValue();
        
        if (prev == 0) {
            return curr > 0 ? 100.0 : 0.0;
        }
        return ((curr - prev) / prev) * 100;
    }
}
