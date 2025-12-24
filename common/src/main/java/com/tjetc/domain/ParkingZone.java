package com.tjetc.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ParkingZone implements Serializable {
    private Integer id;//停车区域id
    private Integer lotId;//停车场id
    private String name;//停车区域名称
    private int totalSpaces;//总车位
    private int availableSpaces;//可用车位
    private List<ParkingSpace> spaces;

    public ParkingZone(Integer lotId, String name, int totalSpaces, int availableSpaces) {
        this.lotId = lotId;
        this.name = name;
        this.totalSpaces = totalSpaces;
        this.availableSpaces = availableSpaces;
    }

    public ParkingZone(Integer id, Integer lotId, String name, int totalSpaces, int availableSpaces) {
        this.id = id;
        this.lotId = lotId;
        this.name = name;
        this.totalSpaces = totalSpaces;
        this.availableSpaces = availableSpaces;
    }
}
