package com.tjetc.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MonthlyRental implements Serializable {
    private Integer id;
    private int vehicleId;//车辆ID
    private int userId;//用户ID
    private String startDate;//开始日期
    private String endDate;//结束日期
    private double accountBalance;//账户余额
    private int status;//状态: 0-过期 1-有效
}
