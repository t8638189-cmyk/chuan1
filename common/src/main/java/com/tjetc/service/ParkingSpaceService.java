package com.tjetc.service;

import com.tjetc.domain.ParkingSpace;
import com.tjetc.vo.Result;

import java.util.List;

public interface ParkingSpaceService {
    List<ParkingSpace> findAll();

    List<ParkingSpace> findAvailableSpaces();

    List<ParkingSpace> findByZoneId(int zoneId);

    List<ParkingSpace> pageList(int pageNum, int pageSize);

    Result add(ParkingSpace parkingSpace);

    Result update(ParkingSpace parkingSpace);

    ParkingSpace findById(int id);


    Result updateStatus(int id, String oldStatus, String newStatus);

    Result del(int id);
}
