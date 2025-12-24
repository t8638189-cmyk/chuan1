package com.tjetc.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Coupon implements Serializable {
    private Integer id; //
    private String code;//优惠码
    private String couponType;//类型: discount-折扣, deduction-满减
    private double discountRate;//折扣率(0-1)
    private double deductionAmount;//满减金额
    private double minAmount;//最低消费金额
    private  String startDate;//有效期开始
    private  String endDate;//有效期结束
    private int status;//状态: 0-禁用 1-启用
}
