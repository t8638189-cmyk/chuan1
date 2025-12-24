package com.tjetc.service.impl;

import com.tjetc.dao.*;
import com.tjetc.dao.impl.*;
import com.tjetc.domain.*;
import com.tjetc.service.UserService;
import com.tjetc.vo.Result;

import java.sql.SQLException;
import java.util.List;

public class UserServiceImpl implements UserService {
    private final UserDao userDao=new UserDaoImpl();
    private final VehicleDao vehicleDao=new VehicleDaoImpl();
    private final MonthlyRentalDao monthlyRentalDao=new MonthlyRentalDaoImpl();
    private final SpaceReservationDao spaceReservationDao=new SpaceReservationDaoImpl();
    private final CouponUsageDao couponUsageDao=new CouponUsageDaoImpl();
    private final ParkingRecordDao parkingRecordDao=new ParkingRecordDaoImpl();

    @Override
    public User findById(int userId){
        try {
            return userDao.findById(userId);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Result login(String username, String password) {
        Result result = new Result();
        try {
            User user =userDao.findByUsername(username);
            if (null == user) {
                result.setCode(100).setMsg("用户名不存在");
            } else {
                if (!user.getPassword().equals(password)) {
                    result.setCode(501).setMsg("密码错误");
                } else {
                    result.setCode(200).setMsg("登录成功").setData(user);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public User findByUsername(String username) {
        try {
            return userDao.findByUsername(username);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Result register(User user) {
        Result result = new Result();
        try {
            int rows = userDao.add(user);
            if (rows == 1) {
                result.setCode(200).setMsg("注册成功!");
            } else {
                result.setCode(500).setMsg("注册失败!");
            }
        } catch (SQLException e) {
            result.setCode(500).setMsg("注册失败!");
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public List<User> findAll() {
        try {
            return userDao.findAll();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Result update(User user) {
        Result result = new Result();
        try {
            int rows = userDao.update(user);
            if (rows == 1) {
                result.setCode(200).setMsg("修改成功!");
            } else {
                result.setCode(500).setMsg("修改失败!");
            }
        } catch (SQLException e) {
            result.setCode(500).setMsg("修改失败!");
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public Result del(int id) {
        Result result = new Result();
        try {
            Vehicle vehicle=vehicleDao.findByUid(id);
            MonthlyRental monthlyRental=monthlyRentalDao.findByUid(id);
            SpaceReservation spaceReservation=spaceReservationDao.findByUid(id);
            CouponUsage couponUsage=couponUsageDao.findByUid(id);
            List<ParkingRecord> recordList=parkingRecordDao.findByUid(id);
            if (vehicle!=null||monthlyRental!=null||spaceReservation!=null||couponUsage!=null){
                result.setCode(500).setMsg("该用户有未完成订单，请先完成订单");
            }else {
                int rows = userDao.del(id);
                if (rows == 1) {
                    result.setCode(200).setMsg("删除成功!");
                } else {
                    result.setCode(500).setMsg("删除失败!");
                }
            }
        } catch (SQLException e) {
            result.setCode(500).setMsg("删除失败");
            throw new RuntimeException(e);
        }
        return result;
    }
}
