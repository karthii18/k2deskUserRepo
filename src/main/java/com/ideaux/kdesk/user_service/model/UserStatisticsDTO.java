package com.ideaux.kdesk.user_service.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserStatisticsDTO {
    private Map<String, RoleStatistics> roleStats;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class RoleStatistics {
        private long count;     // Total active users for this role
        private double ratio;   // Percentage difference between last month and current month
    }
}