package com.tjetc.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ParkingLot implements Serializable {
    private Integer id ;
    private String name;//停车场名称
    private String address;//停车场地址
    private int totalSpaces;//总车位数
    private int availableSpaces;//可用车位数
    private String createTime;//创建时间
    private List<ParkingZone> zones;//包含的停车区域列表

    public ParkingLot(String name, String address, int totalSpaces, int availableSpaces) {
        this.name = name;
        this.address = address;
        this.totalSpaces = totalSpaces;
        this.availableSpaces = availableSpaces;
    }
}
