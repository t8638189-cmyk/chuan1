package com.tjetc.dao.impl;

import com.tjetc.dao.CouponDao;
import com.tjetc.domain.Coupon;
import com.tjetc.utils.Db;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.SQLException;
import java.util.List;

public class CouponDaoImpl implements CouponDao {
    @Override
    public List<Coupon> findAll() throws SQLException {
        return Db.runner.query("select * from coupon",
                new BeanListHandler<>(Coupon.class,Db.processor));
    }
    @Override
    public List<Coupon> findActiveOnes() throws SQLException {
        return Db.runner.query("select * from coupon where status=1",
                new BeanListHandler<>(Coupon.class,Db.processor));
    }
    @Override
    public int add(Coupon coupon) throws SQLException {
        return Db.runner.update("insert into coupon(code, coupon_type, discount_rate, deduction_amount, min_amount, start_date, end_date, status) values(?,?,?,?,?,?,?,?)",
                coupon.getCode(), coupon.getCouponType(), coupon.getDiscountRate(), coupon.getDeductionAmount(),
                coupon.getMinAmount(), coupon.getStartDate(), coupon.getEndDate(), coupon.getStatus());
    }
    @Override
    public Coupon findById(int id) throws SQLException {
        return Db.runner.query("select * from coupon where id=?",
                new BeanHandler<>(Coupon.class,Db.processor), id);
    }
    @Override
    public Coupon findByCode(String code) throws SQLException {
        return Db.runner.query("select * from coupon where code=?",
                new BeanHandler<>(Coupon.class,Db.processor), code);
    }
    @Override
    public int update(Coupon coupon)  {
        try {
            return Db.runner.update("update coupon set code=?, coupon_type=?, discount_rate=?, deduction_amount=?, min_amount=?, start_date=?, end_date=?, status=? where id=?",
                    coupon.getCode(), coupon.getCouponType(), coupon.getDiscountRate(), coupon.getDeductionAmount(),
                    coupon.getMinAmount(), coupon.getStartDate(), coupon.getEndDate(), coupon.getStatus(), coupon.getId());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int del(int id) throws SQLException {
        return Db.runner.update("delete from coupon where id=?", id);
    }
}
