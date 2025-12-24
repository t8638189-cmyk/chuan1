package com.tjetc.dao;

import com.tjetc.domain.ParkingRecord;

import java.sql.SQLException;
import java.util.List;

public interface ParkingRecordDao {
    ParkingRecord findById(int id) throws SQLException;

    int add(ParkingRecord parkingRecord) throws SQLException;

    List<ParkingRecord> findUnpaidRecords(Integer userId) throws SQLException;

    List<ParkingRecord> pageList(int curPage, int pageSize) throws SQLException;

    List<ParkingRecord> findAll() throws SQLException;

    int del(int id) throws SQLException;

    List<ParkingRecord> findByUid(int id) throws SQLException;

    ParkingRecord findBySid(int id) throws SQLException;

    int update(ParkingRecord record) throws SQLException;
}
