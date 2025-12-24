package com.tjetc.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CouponUsage implements Serializable {
    private Integer id;
    private int couponId;//优惠券ID
    private int userId;//用户ID
    private int parkingRecordId;//停车记录ID
    private String useTime;//使用时间
}
