package com.food_delivery_app.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class DashboardResponseDto {

    private Long totalUsers;

    private Long totalOrders;

    private Long totalFoods;

    private Long totalPayments;

    private Double totalRevenue;
}
