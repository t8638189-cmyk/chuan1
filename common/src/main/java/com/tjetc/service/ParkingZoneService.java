package com.tjetc.service;

import com.tjetc.domain.ParkingZone;
import com.tjetc.vo.Result;

import java.util.List;

public interface ParkingZoneService {
    // 查询区域详情（包含车位列表及统计）
    ParkingZone findDetailById(int zoneId);

    List<ParkingZone> findAll();

    List<ParkingZone> pageList(int curPage, int pageSize);

    Result add(ParkingZone parkingZone);

    Result update(ParkingZone parkingZone);

    Result del(int id);
}
