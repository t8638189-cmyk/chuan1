package com.tjetc.dao;

import com.tjetc.domain.CouponUsage;

import java.sql.SQLException;

public interface CouponUsageDao {
     void add(int userId, int couponId, int recordId) throws SQLException;

    CouponUsage findById(int id) throws SQLException;

    CouponUsage findByParkingRecordId(int id) throws SQLException;

    CouponUsage findByUid(int id) throws SQLException;
}
