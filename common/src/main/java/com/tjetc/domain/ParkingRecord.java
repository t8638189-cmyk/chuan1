package com.tjetc.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ParkingRecord implements  Serializable {
    private Integer id;
    private String licensePlate;//车牌号
    private int spaceId;//车位ID
    private int userId;//用户ID
    private String entryTime;//入场时间
    private String exitTime;//出场时间
    private double fee;//停车费用
    private int paymentStatus;//支付状态: 0-未支付 1-已支付
    private  String vehicleType;//车辆类型
}
