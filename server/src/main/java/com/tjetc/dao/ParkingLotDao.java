package com.tjetc.dao;

import com.tjetc.domain.ParkingLot;
import com.tjetc.domain.ParkingZone;

import java.sql.SQLException;
import java.util.List;

public interface ParkingLotDao {
    List<ParkingLot> findAll() throws SQLException;

    int add(ParkingLot parkingLot) throws SQLException;

    int update(int id, String name, String address) throws SQLException;
    List<ParkingZone> findZonesByLotId(int lotId) throws SQLException;

    ParkingLot findById(int lotId) throws SQLException;

    void updateSpaces(ParkingLot parkingLot) throws SQLException;

    int del(int id) throws SQLException;
}
