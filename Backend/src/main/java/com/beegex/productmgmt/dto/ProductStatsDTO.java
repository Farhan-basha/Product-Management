package com.beegex.productmgmt.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductStatsDTO {
    
    private Long totalProducts;
    private Long activeProducts;
    private Long inactiveProducts;
    private Long lowStock;
    private Long outOfStock;
    private Long wellStocked;
    
    private Double totalValue;
    private Double averagePrice;
    private Double totalRevenuePotential;
    
    private Long totalCategories;
    private Map<String, Long> categoryBreakdown;
    
    private Long totalStockUnits;
    private Long averageStockPerProduct;
}
