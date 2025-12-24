package com.tjetc.view.admin.parking;

import com.tjetc.Util.Util;
import com.tjetc.domain.*;
import com.tjetc.proxy.ClientProxy;
import com.tjetc.service.*;
import com.tjetc.vo.Result;

import java.util.List;
import java.util.Scanner;

public class AdminParkingRecordView {
    private final CouponUserService couponUserService =(CouponUserService) ClientProxy.getProxy(CouponUserService.class);
    private final Scanner sc= Util.scanner;
    private final ParkingSpaceService parkingSpaceService =(ParkingSpaceService) ClientProxy.getProxy(ParkingSpaceService.class);
    private final CouponService couponService=(CouponService) ClientProxy.getProxy(CouponService.class);
    private final ParkingRecordService parkingRecordService=(ParkingRecordService) ClientProxy.getProxy(ParkingRecordService.class);
    private final UserService userService=(UserService) ClientProxy.getProxy(UserService.class);
    public void start() {
        while (true){
            System.out.println("=========== 停车记录管理 ===========");
            System.out.println("1:停车记录分页列表");
            System.out.println("2:查看所有停车记录");
            System.out.println("3:车辆出场结算");
            System.out.println("4:删除停车记录");
            System.out.println("0:返回上一级");
            System.out.println("请输入功能编号(0-4):");
            int i = sc.nextInt();
            switch (i){
                case 1:
                    pageList();
                    break;
                case 2:
                    findAll();
                    break;
                case 3:
                    VehicleLeave();
                    break;
                case 4:
                    delRecord();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("输入有误");
                    break;
            }
        }
    }

    private void delRecord() {
        System.out.println("请输入要删除的记录id:");
        int id = sc.nextInt();
        Result result=parkingRecordService.del(id);
        System.out.println(result.getMsg());
    }

    private void VehicleLeave() {
         List<ParkingRecord> Alllist=parkingRecordService.findAll();
         if (Alllist!=null&&Alllist.size()>0)
         {
             for (ParkingRecord record : Alllist) {
                 if(record.getPaymentStatus()==0){
                     System.out.println(record);
                 }
             }
         }else {
             System.out.println("暂无数据");
         }
        System.out.println("请输入要出场结算的停车记录id:");
        int id = sc.nextInt();
        ParkingRecord parkingRecord=parkingRecordService.findById(id);

        List<CouponUser> list= couponUserService.findByUid(parkingRecord.getUserId());
        int couponId=0;
        if (list!=null && !list.isEmpty()) {
            System.out.println("检测到有优惠券，请选择要使用的优惠券:");
            for (CouponUser couponUser : list) {
                int CouponId = couponUser.getCouponId();
                Coupon coupon = couponService.findById(CouponId);
                System.out.println(coupon);
            }
            System.out.println("请输入要使用的优惠券ID");
            couponId = sc.nextInt();
        }
        Result result = parkingRecordService.checkout(parkingRecord.getId(),parkingRecord.getUserId(),couponId);
        System.out.println(result.getMsg());

        if (result.getCode() == 200) {
            // 更新车位状态为可用
            parkingSpaceService.updateStatus(parkingRecord.getSpaceId(), "occupied","available");
            System.out.println("车位已释放，请继续支付费用");
        }
    }

    private void findAll() {
        List<ParkingRecord> list=parkingRecordService.findAll();
        if (list!=null&&!list.isEmpty()){
            for (ParkingRecord parkingRecord : list) {
                ParkingSpace parkingSpace=parkingSpaceService.findById(parkingRecord.getSpaceId());
                User user=userService.findById(parkingRecord.getUserId());
                System.out.println(
                        "停车记录id:"+parkingRecord.getId()+
                        ",车牌号:"+ parkingRecord.getLicensePlate()+
                        ",车位编号:"+parkingSpace.getSpaceNumber()+
                        ",用户:"+user.getName()+
                        ",入场时间:"+parkingRecord.getEntryTime()+
                        ",出场时间:"+parkingRecord.getExitTime()+
                        ",费用:"+parkingRecord.getFee()+
                        ",支付状态:"+(parkingRecord.getPaymentStatus()==1?"已支付":"未支付")+
                        ",车辆类型:"+parkingRecord.getVehicleType()
                );
            }
        }else {
            System.out.println("暂无数据");
        }
    }

    private void pageList() {
        System.out.println("请输入当前页:");
        int curPage = sc.nextInt();
        System.out.println("请输入每页显示条数:");
        int pageSize = sc.nextInt();
        List<ParkingRecord> list=parkingRecordService.pageList(curPage,pageSize);
        if (list!=null&&!list.isEmpty()){
            for (ParkingRecord parkingRecord : list) {
                ParkingSpace parkingSpace=parkingSpaceService.findById(parkingRecord.getSpaceId());
                User user=userService.findById(parkingRecord.getUserId());
                System.out.println(
                        "停车记录id:"+parkingRecord.getId()+
                                ",车牌号:"+ parkingRecord.getLicensePlate()+
                                ",车位编号:"+parkingSpace.getSpaceNumber()+
                                ",用户:"+user.getName()+
                                ",入场时间:"+parkingRecord.getEntryTime()+
                                ",出场时间:"+parkingRecord.getExitTime()+
                                ",费用:"+parkingRecord.getFee()+
                                ",支付状态:"+(parkingRecord.getPaymentStatus()==1?"已支付":"未支付")+
                                ",车辆类型:"+parkingRecord.getVehicleType()
                );
            }
        }else {
            System.out.println("暂无数据");
        }
    }
}
