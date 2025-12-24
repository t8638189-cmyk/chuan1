package com.tjetc.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Vehicle implements Serializable {
    private Integer id;
    private String licensePlate;//车牌号
    private String ownerName;//车主姓名
    private String phone;//联系电话
    private String vehicleType;//车辆类型
    private String color;//车辆颜色
    private int userId;//关联用户ID

    public Vehicle(String licensePlate, String ownerName, String phone, String vehicleType, String color, int userId) {
        this.licensePlate = licensePlate;
        this.ownerName = ownerName;
        this.phone = phone;
        this.vehicleType = vehicleType;
        this.color = color;
        this.userId = userId;
    }
}
