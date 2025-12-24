package com.tjetc.dao;

import com.tjetc.domain.Coupon;

import java.sql.SQLException;
import java.util.List;

public interface CouponDao {
    List<Coupon> findAll() throws SQLException;

    List<Coupon> findActiveOnes() throws SQLException;

    int add(Coupon coupon) throws SQLException;

    Coupon findById(int id) throws SQLException;

    Coupon findByCode(String code) throws SQLException;

    int update(Coupon coupon);

    int del(int id) throws SQLException;
}
