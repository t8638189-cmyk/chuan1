package com.tjetc.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ParkingSpace implements Serializable {
    private Integer id;
    private String spaceNumber;  //车位编号
    private Integer zoneId;      //区域id
    private String floor;       //楼层
    private String type; // regular, vip, disabled 类型
    private String status; // available, occupied 状态
    private String createTime; //创建时间

    public ParkingSpace(String spaceNumber, Integer zoneId, String floor, String type, String status) {
        this.spaceNumber = spaceNumber;
        this.zoneId = zoneId;
        this.floor = floor;
        this.type = type;
        this.status = status;
    }

    public ParkingSpace(Integer id, String spaceNumber, Integer zoneId, String floor, String type, String status) {
        this.id = id;
        this.spaceNumber = spaceNumber;
        this.zoneId = zoneId;
        this.floor = floor;
        this.type = type;
        this.status = status;
    }
}
