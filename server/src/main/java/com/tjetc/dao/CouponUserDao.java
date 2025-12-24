package com.tjetc.dao;

import com.tjetc.domain.CouponUser;
import com.tjetc.vo.Result;

import java.sql.SQLException;
import java.util.List;

public interface CouponUserDao {

    int grant(int couponId, int userId) throws SQLException;

    List<CouponUser> findByUid(int userId) throws SQLException;
}
