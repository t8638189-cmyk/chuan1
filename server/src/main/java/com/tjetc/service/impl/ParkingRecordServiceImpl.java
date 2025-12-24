package com.tjetc.service.impl;

import com.mysql.cj.util.Util;
import com.tjetc.dao.*;
import com.tjetc.dao.impl.*;
import com.tjetc.domain.*;
import com.tjetc.service.ParkingRecordService;
import com.tjetc.vo.Result;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class ParkingRecordServiceImpl implements ParkingRecordService {
    private final ParkingRecordDao parkingRecordDao = new ParkingRecordDaoImpl();
    private final CouponUsageDao couponUsageDao = new CouponUsageDaoImpl();
    private final CouponDao couponDao =new CouponDaoImpl();
    private final ChargingRuleDao chargingRuleDao =new ChargingRuleDaoImpl();
    private final UserDao userDao =new UserDaoImpl();
    @Override
    public Result add(ParkingRecord parkingRecord){
        Result result = new Result();
        try {
            User user = userDao.findById(parkingRecord.getUserId());
            if (user == null) {
                result.setCode(400).setMsg("用户不存在");
                return result;
            }
            int rows = parkingRecordDao.add(parkingRecord);
            if (rows == 1) {
                result.setCode(200).setMsg("车辆入场登记成功");
            } else {
                result.setCode(500).setMsg("车辆入场登记失败");
            }
            return result;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public List<ParkingRecord> findUnpaidRecords(Integer userId){
        try {
            return parkingRecordDao.findUnpaidRecords(userId);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ParkingRecord> pageList(int curPage, int pageSize) {
        try {
            return parkingRecordDao.pageList(curPage,pageSize);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ParkingRecord> findAll() {
        try {
            return parkingRecordDao.findAll();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ParkingRecord findById(int id) {
        try {
            return parkingRecordDao.findById(id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Result del(int id) {
        Result result = new Result();
        try {
            CouponUsage couponUsage=couponUsageDao.findByParkingRecordId(id);
            if (couponUsage!=null){
                result.setCode(500).setMsg("该条停车记录被使用中，无法删除");
            }else {
                int rows=parkingRecordDao.del(id);
                if (rows == 1) {
                    result.setCode(200).setMsg("删除成功");
                } else {
                    result.setCode(500).setMsg("删除失败");
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return result;
    }
    @Override
    public Result checkout(int recordId, int userId, int couponId) {
        Result result = new Result();
        try {
            ParkingRecord record = parkingRecordDao.findById(recordId);
            if (record == null || record.getPaymentStatus() == 1) {
                return result.setCode(400).setMsg("记录无效或已结算");
            }

            String exitTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            long hours = calculateHours(record.getEntryTime(), exitTime);

            ChargingRule rule = chargingRuleDao.findByType(record.getVehicleType());
            double baseFee = rule.getBaseFee();
            double hourlyFee = rule.getHourlyFee();
            double originalFee = baseFee + hours * hourlyFee;

            Coupon coupon = (couponId > 0) ? couponDao.findById(couponId) : null;
            double fee = originalFee;

            if (coupon != null) {
                if ("discount".equals(coupon.getCouponType())) {
                    fee = originalFee * coupon.getDiscountRate();
                    result.setMsg("车辆出场结算成功，使用折扣券，费用：" + String.format("%.2f", fee) + "元");
                } else if ("deduction".equals(coupon.getCouponType())) {
                    fee = originalFee - coupon.getDeductionAmount();
                    if (fee < 0) fee = 0;
                    result.setMsg("车辆出场结算成功，使用满减券，费用：" + String.format("%.2f", fee) + "元");
                } else {
                    result.setMsg("车辆出场结算成功，优惠券类型不支持，费用：" + String.format("%.2f", fee) + "元");
                }
                couponUsageDao.add(couponId,userId,recordId);
            } else {
                result.setMsg("车辆出场结算成功，无可用优惠券，费用：" + String.format("%.2f", fee) + "元");
            }

            record.setPaymentStatus(1);
            record.setExitTime(exitTime);
            record.setFee(fee);
            int updateRows = parkingRecordDao.update(record);
            if (updateRows <= 0) {
                return result.setCode(500).setMsg("更新停车记录失败，请重试");
            }
            result.setCode(200);
            return result;
        } catch (Exception e) {
            e.printStackTrace();
            return result.setCode(500).setMsg("结算失败：" + e.getMessage());
        }
    }
    @Override
    public List<ParkingRecord> findByUid(Integer id){
        try {
            return parkingRecordDao.findByUid(id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public  static long calculateHours(String entryTime, String exitTime) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            Date entry = sdf.parse(entryTime);
            Date exit = sdf.parse(exitTime);
            long diff = exit.getTime() - entry.getTime();
            long hours = diff / (1000 * 60 * 60);
            if (diff % (1000 * 60 * 60) > 0) {
                hours++; // 不足一小时按一小时计算
            }
            return hours;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
