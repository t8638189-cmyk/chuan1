package com.tjetc.service;

import com.tjetc.domain.ParkingLot;
import com.tjetc.vo.Result;

import java.util.List;

public interface ParkingLotService {
    // 查询停车场详情（包含区域及车位统计）
    ParkingLot findDetailById(int lotId);

    List<ParkingLot> findAll();

    Result add(ParkingLot parkingLot);

    Result update(int id, String name, String address);

    Result del(int id);
}
