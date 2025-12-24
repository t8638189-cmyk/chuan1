package com.tjetc.dao.impl;

import com.tjetc.dao.CouponUsageDao;
import com.tjetc.domain.CouponUsage;
import com.tjetc.utils.Db;
import org.apache.commons.dbutils.handlers.BeanHandler;

import java.sql.SQLException;

public class CouponUsageDaoImpl implements CouponUsageDao {
    @Override
    public CouponUsage findById(int id) throws SQLException {
        return Db.runner.query("select * from coupon_usage where id=?",new BeanHandler<>(CouponUsage.class,Db.processor),id);
    }

    @Override
    public CouponUsage findByParkingRecordId(int id) throws SQLException {
        return Db.runner.query("select * from coupon_usage where parking_record_id=?",new BeanHandler<>(CouponUsage.class,Db.processor),id);
    }

    @Override
    public CouponUsage findByUid(int id) throws SQLException {
        return Db.runner.query("select * from coupon_usage where user_id=?",new BeanHandler<>(CouponUsage.class,Db.processor),id);
    }

    @Override
    public void add(int couponId,int userId,int recordId) throws SQLException {
        Db.runner.update("insert into coupon_usage(coupon_id,user_id,parking_record_id,use_time) values (?,?,?,now())",couponId,userId,recordId);
    }
}
