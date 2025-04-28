package com.ideaux.kdesk.user_service.service;


import com.ideaux.kdesk.user_service.customData.UserRole;
import com.ideaux.kdesk.user_service.model.UserStatisticsDTO;
import com.ideaux.kdesk.user_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class UserStatisticsService {

    private final UserRepository userRepository;

    public UserStatisticsDTO getUserStatistics() {
        Map<String, UserStatisticsDTO.RoleStatistics> roleStats = new HashMap<>();

        // Get current month and last month date ranges
        LocalDateTime currentMonthStart = YearMonth.now().atDay(1).atStartOfDay();
        LocalDateTime currentMonthEnd = YearMonth.now().plusMonths(1).atDay(1).atStartOfDay();
        LocalDateTime lastMonthStart = YearMonth.now().minusMonths(1).atDay(1).atStartOfDay();
        LocalDateTime lastMonthEnd = YearMonth.now().atDay(1).atStartOfDay();

        // Calculate statistics for each role
        for (UserRole role : UserRole.values()) {
            // Get total active users for this role
            long totalActiveUsers = userRepository.countActiveUsersByRole(role);

            // Get user counts for current and last month
            long currentMonthUsers = userRepository.countUsersByRoleAndRegistrationPeriod(
                    role, currentMonthStart, currentMonthEnd);
            long lastMonthUsers = userRepository.countUsersByRoleAndRegistrationPeriod(
                    role, lastMonthStart, lastMonthEnd);

            // Calculate ratio (percentage difference)
            double ratio = calculateRatio(lastMonthUsers, currentMonthUsers);

            // Add to map
            roleStats.put(role.name().toLowerCase(), UserStatisticsDTO.RoleStatistics.builder()
                    .count(totalActiveUsers)
                    .ratio(ratio)
                    .build());
        }

        return UserStatisticsDTO.builder()
                .roleStats(roleStats)
                .build();
    }

    /**
     * Calculate percentage difference between last month and current month
     * Formula: ((current - previous) / previous) * 100
     * If previous is 0, we return 100% if current is positive, or 0% if current is 0
     */
    private double calculateRatio(long previousValue, long currentValue) {
        if (previousValue == 0) {
            return currentValue > 0 ? 100.0 : 0.0;
        }
        return ((double) (currentValue - previousValue) / previousValue) * 100.0;
    }
}