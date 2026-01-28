package com.beegex.productmgmt.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WeeklyReportDTO {
    
    private WeeklyData currentWeek;
    private WeeklyData lastWeek;
    private WeeklyComparison comparison;
    private List<WeeklyTrend> last4Weeks;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class WeeklyData {
        private Long productsAdded;
        private Double totalValue;
        private Double avgPrice;
        private Long totalStock;
        private Long categories;
        private Instant startDate;
        private Instant endDate;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class WeeklyComparison {
        private Double productsChange;
        private Double valueChange;
        private Double avgPriceChange;
        private Double stockChange;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class WeeklyTrend {
        private String week;
        private Long productsAdded;
        private Double totalValue;
        private String startDate;
        private String endDate;
    }
}
