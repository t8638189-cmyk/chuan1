package com.tjetc.service.impl;

import com.tjetc.dao.CouponUserDao;
import com.tjetc.dao.impl.CouponUserDaoImpl;
import com.tjetc.domain.CouponUser;
import com.tjetc.service.CouponUserService;
import com.tjetc.vo.Result;

import java.sql.SQLException;
import java.util.List;

public class CouponUserServiceImpl implements CouponUserService {
    private CouponUserDao couponUserDao=new CouponUserDaoImpl();
    @Override
    public Result grant(int couponId,int userId){
        Result result=new Result();
        int rows= 0;
        try {
            rows = couponUserDao.grant(couponId,userId);
            if (rows==1){
                result.setCode(200).setMsg("发放成功");
            }else {
                result.setCode(500).setMsg("发放失败");
            }
            return result;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public List<CouponUser> findByUid(Integer userId) {
        try {
            return couponUserDao.findByUid(userId);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
