package com.tjetc.view.user;

import com.tjetc.Util.Util;
import com.tjetc.domain.*;
import com.tjetc.proxy.ClientProxy;
import com.tjetc.service.*;
import com.tjetc.vo.Result;

import java.util.List;
import java.util.Scanner;

public class UserHomeView {
    private final CouponUserService couponUserService = (CouponUserService) ClientProxy.getProxy(CouponUserService.class);
    private final CouponService couponService = (CouponService) ClientProxy.getProxy(CouponService.class);
    private final Scanner sc = Util.scanner;
    private final ParkingRecordService parkingRecordService = (ParkingRecordService) ClientProxy.getProxy(ParkingRecordService.class);
    private final ParkingSpaceService parkingSpaceService = (ParkingSpaceService) ClientProxy.getProxy(ParkingSpaceService.class);
    private final UserService userService = (UserService) ClientProxy.getProxy(UserService.class);
    private final VehicleService vehicleService = (VehicleService) ClientProxy.getProxy(VehicleService.class);

    public void start() {
        while (true) {
            System.out.println("=========== 停车场系统 ===========");
            System.out.println("1:查看所有车位");
            System.out.println("2:查看可用车位");
            System.out.println("3:按区域查询车位");
            System.out.println("4:车位分页查询");
            System.out.println("5:车辆入场登记");
            System.out.println("6:车辆出场结算");
            System.out.println("7:查询停车记录");
            System.out.println("8:添加车辆");
            System.out.println("0:退出登录");
            System.out.println("请输入功能编号(0-8):");
            int i = sc.nextInt();
            switch (i) {
                case 1:
                    findAll();
                    break;
                case 2:
                    findAvailableSpaces();
                    break;
                case 3:
                    findByZone();
                    break;
                case 4:
                    pageList();
                    break;
                case 5:
                    parkingEntry();
                    break;
                case 6:
                    parkingLeave();
                    break;
                case 7:
                    findRecord();
                    break;
                case 8:
                    addVehicle();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("输入有误");
                    break;
            }
        }
    }

    private void addVehicle() {
        System.out.println("请输入车牌号:");
        String licensePlate = sc.next();
        System.out.println("请输入车主姓名:");
        String ownerName = sc.next();
        System.out.println("请输入联系手机号:");
        String phone;
        while (true){
            System.out.println("请输入联系手机号:");
            phone = sc.next();
            if (!phone.matches("1[356789]\\d{9}")){
                System.out.println("手机号码格式不正确，请重新输入!");
            }else {
                break;
            }
        }
        System.out.println("请输入车辆类型(大中小型车):");
        String vehicleType = sc.next();
        System.out.println("请输入车身颜色:");
        String color = sc.next();
        Vehicle vehicle = new Vehicle(licensePlate, ownerName, phone,vehicleType, color, Util.loginUser.getId());
        Result result=vehicleService.addVehicle(vehicle);
        System.out.println(result.getMsg());
    }

    private void findRecord() {
        System.out.println("============ 查询停车记录 ============");
        System.out.println("您的所有停车记录:");
        List<ParkingRecord> records = parkingRecordService.findByUid(Util.loginUser.getId());
        if (records != null && !records.isEmpty()) {
            for (ParkingRecord record : records) {
                ParkingSpace parkingSpace=parkingSpaceService.findById(record.getSpaceId());
                User user=userService.findById(record.getUserId());
                System.out.println(
                        "停车记录id:"+record.getId()+
                                ",车牌号:"+ record.getLicensePlate()+
                                ",车位编号:"+parkingSpace.getSpaceNumber()+
                                ",用户:"+user.getName()+
                                ",入场时间:"+record.getEntryTime()+
                                ",出场时间:"+record.getExitTime()+
                                ",费用:"+record.getFee()+
                                ",支付状态:"+(record.getPaymentStatus()==1?"已支付":"未支付")+
                                ",车辆类型:"+record.getVehicleType()
                );
            }
        } else {
            System.out.println("未发现您的停车记录");
        }

    }

    private void parkingLeave() {
        Integer userId = Util.loginUser.getId();
        System.out.println("=========== 车辆出场结算 ===========");
        List<ParkingRecord> unpaidRecords = parkingRecordService.findUnpaidRecords(userId);
        System.out.println("未结算车辆列表:");
        for (ParkingRecord record : unpaidRecords) {
            System.out.println("记录ID: " + record.getId() + ", 车牌号: " + record.getLicensePlate() + ", 入场时间: " + record.getEntryTime() + ", 车位ID: " + record.getSpaceId());
        }
        System.out.println("请输入要结算的停车记录ID:");
        int recordId = Util.scanner.nextInt();
        // 查询记录
        ParkingRecord record = parkingRecordService.findById(recordId);
        // 结算
        List<CouponUser> list = couponUserService.findByUid(userId);
        int couponId = 0;
        if (list != null && !list.isEmpty()) {
            System.out.println("检测到有优惠券，请选择要使用的优惠券:");
            for (CouponUser couponUser : list) {
                int CouponId = couponUser.getCouponId();
                Coupon coupon = couponService.findById(CouponId);
                System.out.println(
                        "优惠券id:"+coupon.getId()+
                                ",优惠码:"+coupon.getCode()+
                                ",类型:"+(coupon.getCouponType().equals("discount")?"折扣":"满减")+
                                ",折扣率:"+coupon.getDiscountRate()+
                                ",满减金额:"+coupon.getDeductionAmount()+
                                ",最低消费金额:"+coupon.getMinAmount()+
                                ",有效期开始:"+coupon.getStartDate()+
                                ",有效期结束:"+coupon.getEndDate()+
                                ",状态:"+(coupon.getStatus()==1?"启用中":"禁用中")
                );
            }
            System.out.println("请输入要使用的优惠券ID");
            couponId = sc.nextInt();
        }
        Result result = parkingRecordService.checkout(recordId, userId, couponId);
        System.out.println(result.getMsg());

        if (result.getCode() == 200) {
            // 更新车位状态为可用
            parkingSpaceService.updateStatus(record.getSpaceId(), "occupied", "available");
            System.out.println("车位已释放，请继续支付费用");
        }
    }

    private void parkingEntry() {
        System.out.println("=========== 车辆入场登记 ===========");
        List<ParkingSpace> availableSpaces = parkingSpaceService.findAvailableSpaces();
        if (availableSpaces == null || availableSpaces.isEmpty()) {
            System.out.println("当前没有可用车位");
        }
        System.out.println("可用车位列表为:");
        for (ParkingSpace space : availableSpaces) {
            System.out.println(space);
        }
        System.out.println("请输入车位ID:");
        int spaceId = Util.scanner.nextInt();
        String licensePlate;
        Vehicle vehicle;
        while (true){
            System.out.println("请输入车牌号:");
            licensePlate = Util.scanner.next();
            vehicle = vehicleService.findByPlate(licensePlate);
            if (vehicle == null) {
                System.out.println("该车不存在");
            }else if (vehicle.getUserId() != Util.loginUser.getId()){
                System.out.println("您不是该车的车主");
            }else {
                break;
            }
        }

        int userId = Util.loginUser.getId();
        ParkingRecord record = new ParkingRecord();
        record.setSpaceId(spaceId);
        record.setLicensePlate(licensePlate);
        record.setVehicleType(vehicle.getVehicleType());
        record.setUserId(userId);
        record.setPaymentStatus(0);

        Result result = parkingRecordService.add(record);
        System.out.println(result.getMsg());
        if (result.getCode() == 200) {
            parkingSpaceService.updateStatus(spaceId, "available", "occupied");
        }
    }

    private void pageList() {
        System.out.println("=========== 车位分页查询 ===========");
        System.out.println("请输入页数:");
        int pageNum = Util.scanner.nextInt();
        System.out.println("请输入每页显示的数量");
        int pageSize = Util.scanner.nextInt();
        try {
            List<ParkingSpace> list = parkingSpaceService.pageList(pageNum, pageSize);
            if (list != null && !list.isEmpty()) {
                for (ParkingSpace space : list) {
                    System.out.println(
                            "停车区域id:"+space.getId()+
                                    ",车位编号:"+space.getSpaceNumber()+
                                    ",楼层:"+space.getFloor()+",车位类型:"+
                                    space.getType()+
                                    ",车位状态:"+space.getStatus()+
                                    ",创建时间:"+space.getCreateTime()
                    );
                }
            } else {
                System.out.println("该区域暂无车位");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void findByZone() {
        System.out.println("=========== 按区域查询车位 ===========");
        System.out.println("请输入停车区域ID:");
        int zoneId = Util.scanner.nextInt();
        try {
            List<ParkingSpace> list = parkingSpaceService.findByZoneId(zoneId);
            if (list != null && !list.isEmpty()) {
                for (ParkingSpace space : list) {
                    System.out.println(
                            "停车区域id:"+space.getId()+
                                    ",车位编号:"+space.getSpaceNumber()+
                                    ",楼层:"+space.getFloor()+",车位类型:"+
                                    space.getType()+
                                    ",车位状态:"+space.getStatus()+
                                    ",创建时间:"+space.getCreateTime()
                    );
                }
            } else {
                System.out.println("该区域暂无车位");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void findAvailableSpaces() {
        System.out.println("=========== 可用车位列表==========");
        List<ParkingSpace> list = parkingSpaceService.findAvailableSpaces();
        if (list != null && !list.isEmpty()) {
            for (ParkingSpace parkingSpace : list) {
                System.out.println(
                        "停车区域id:"+parkingSpace.getId()+
                                ",车位编号:"+parkingSpace.getSpaceNumber()+
                                ",楼层:"+parkingSpace.getFloor()+",车位类型:"+
                                parkingSpace.getType()+
                                ",车位状态:"+parkingSpace.getStatus()+
                                ",创建时间:"+parkingSpace.getCreateTime()
                );
            }
        } else {
            System.out.println("暂无可用车位");
        }
    }

    private void findAll() {
        System.out.println("=========== 所有车位列表 ===========");
        List<ParkingSpace> list = parkingSpaceService.findAll();
        if (list != null && !list.isEmpty()) {
            for (ParkingSpace parkingSpace : list) {
                System.out.println(
                        "停车区域id:"+parkingSpace.getId()+
                                ",车位编号:"+parkingSpace.getSpaceNumber()+
                                ",楼层:"+parkingSpace.getFloor()+
                                ",车位类型:"+ parkingSpace.getType()+
                                ",车位状态:"+parkingSpace.getStatus()+
                                ",创建时间:"+parkingSpace.getCreateTime()
                );
            }
        } else {
            System.out.println("暂无车位数据");
        }
    }
}
