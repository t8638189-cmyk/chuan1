package com.tjetc.dao;

import com.tjetc.domain.Vehicle;

import java.sql.SQLException;

public interface VehicleDao {
    Vehicle findById(int id) throws SQLException;

    Vehicle findByUid(int id) throws SQLException;

    int add(Vehicle vehicle) throws SQLException;

    Vehicle findByPlate(String licensePlate) throws SQLException;
}
