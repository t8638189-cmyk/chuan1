package com.tjetc.dao;

import com.tjetc.domain.ParkingSpace;
import com.tjetc.vo.Result;

import java.sql.SQLException;
import java.util.List;

public interface ParkingSpaceDao {
    // 统计指定区域的总车位数
    int countTotalByZoneId(int zoneId) throws SQLException;
    // 统计指定区域的可用车位数（status='available'）
    int countAvailableByZoneId(int zoneId) throws SQLException;

    List<ParkingSpace> findAll() throws SQLException;

    List<ParkingSpace> findAvailableSpaces() throws SQLException;

    List<ParkingSpace> findByZoneId(int zoneID) throws SQLException;

    List<ParkingSpace> pageList(int pageNum, int pageSize) throws SQLException;

    int add(ParkingSpace parkingSpace) throws SQLException;

    int update(ParkingSpace parkingSpace) throws SQLException;

    ParkingSpace findById(int id) throws SQLException;

    int updateStatus(int id, String oldStatus, String newStatus) throws SQLException;

    int del(int id) throws SQLException;
}
