package com.tjetc.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
@Data
@NoArgsConstructor
@AllArgsConstructor
//收费规则
public class ChargingRule implements Serializable {
    private Integer id;//车辆id
    private String vehicleType;//车辆类型
    private double baseFee;//基础费用
    private double hourlyFee;//每小时费用
    private int freeMinutes;//免费时长(分钟)
    private double dailyMax;//单日最高收费
    private int status;//0.禁用 1.启用

    public ChargingRule(String vehicleType, double baseFee, double hourlyFee, int freeMinutes, double dailyMax, int status) {
        this.vehicleType = vehicleType;
        this.baseFee = baseFee;
        this.hourlyFee = hourlyFee;
        this.freeMinutes = freeMinutes;
        this.dailyMax = dailyMax;
        this.status = status;
    }
}
