package com.tjetc.dao;

import com.tjetc.domain.ParkingSpace;
import com.tjetc.domain.ParkingZone;

import java.sql.SQLException;
import java.util.List;

public interface ParkingZoneDao {
    List<ParkingSpace> findSpacesByZoneId(int zoneId) throws SQLException;

    ParkingZone findById(int id) throws SQLException;

    List<ParkingZone> findAll() throws SQLException;

    List<ParkingZone> pageList(int curPage, int pageSize) throws SQLException;

    ParkingZone findByName(String name) throws SQLException;

    int add(ParkingZone parkingZone) throws SQLException;

    int update(ParkingZone parkingZone) throws SQLException;

    int del(int id) throws SQLException;

    void updateSpaces(ParkingZone zone) throws SQLException;

    List<ParkingZone> findByLotId(int id) throws SQLException;
}
