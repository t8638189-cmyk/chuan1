package com.tjetc.dao;

import com.tjetc.domain.MonthlyRental;

import java.sql.SQLException;

public interface MonthlyRentalDao {
    MonthlyRental findById(int id) throws SQLException;

    MonthlyRental findByUid(int id) throws SQLException;
}
