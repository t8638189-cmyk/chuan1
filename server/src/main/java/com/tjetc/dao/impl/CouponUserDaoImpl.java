package com.tjetc.dao.impl;

import com.tjetc.dao.CouponUserDao;
import com.tjetc.domain.CouponUser;
import com.tjetc.utils.Db;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.SQLException;
import java.util.List;

public class CouponUserDaoImpl implements CouponUserDao {
    @Override
    public int grant(int couponId,int userId) throws SQLException {
        return Db.runner.update("insert into coupon_user(user_id,coupon_id) values (?,?)",userId,couponId);
    }

    @Override
    public List<CouponUser> findByUid(int userId) throws SQLException {
        return Db.runner.query("select * from coupon_user where user_id=?",new BeanListHandler<>(CouponUser.class,Db.processor),userId);
    }

}
