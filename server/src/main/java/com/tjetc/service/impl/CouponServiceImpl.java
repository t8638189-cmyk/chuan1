package com.tjetc.service.impl;

import com.tjetc.dao.CouponDao;
import com.tjetc.dao.impl.CouponDaoImpl;
import com.tjetc.domain.Coupon;
import com.tjetc.service.CouponService;
import com.tjetc.utils.Db;
import com.tjetc.vo.Result;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.SQLException;
import java.util.List;

public class CouponServiceImpl implements CouponService {
    private CouponDao couponDao = new CouponDaoImpl();
    @Override
    public Coupon findById(int id)  {
        try {
            return couponDao.findById(id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public List<Coupon> findAll()  {
        try {
            return couponDao.findAll();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public List<Coupon> findActiveOnes()  {
        try {
            return couponDao.findActiveOnes();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public Result add(Coupon coupon){
        Result result=new Result();
        int row= 0;
        try {
            row = couponDao.add(coupon);
            if (row==1){
                result.setCode(200).setMsg("添加成功");
            }else {
                result.setCode(500).setMsg("添加失败");
            }
            return result;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
    @Override
    public Result update(Coupon coupon) {
        Result result = new Result();
        // 检查优惠券是否存在
        Coupon existing = null;
        try {
            existing = couponDao.findById(coupon.getId());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        if (existing == null) {
            result.setCode(500).setMsg("该优惠券不存在");
            return result;
        }

        // 检查优惠码是否被其他优惠券占用
        Coupon sameCode = null;
        try {
            sameCode = couponDao.findByCode(coupon.getCode());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        if (sameCode != null && !sameCode.getId().equals(coupon.getId())) {
            result.setCode(500).setMsg("该优惠码已被其他优惠券使用");
            return result;
        }

        int rows = couponDao.update(coupon);
        if (rows == 1) {
            result.setCode(200).setMsg("修改优惠券成功");
        } else {
            result.setCode(500).setMsg("修改优惠券失败");
        }
        return result;
    }
    @Override
    public Result del(int id)  {
        Result result = new Result();
        try {
            // 检查优惠券是否存在
            Coupon existing  = couponDao.findById(id);
            if (existing == null) {
                result.setCode(500).setMsg("该优惠券不存在");
                return result;
            }

            int rows = couponDao.del(id);
            if (rows == 1) {
                result.setCode(200).setMsg("删除优惠券成功");
            } else {
                result.setCode(500).setMsg("删除优惠券失败");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return result;
    }
}
