package com.tjetc.view.admin.parking;

import com.tjetc.Util.Util;
import com.tjetc.domain.ParkingSpace;
import com.tjetc.domain.SpaceReservation;
import com.tjetc.domain.User;
import com.tjetc.proxy.ClientProxy;
import com.tjetc.service.ParkingSpaceService;
import com.tjetc.service.SpaceReservationService;
import com.tjetc.service.UserService;
import com.tjetc.vo.Result;

import java.util.List;
import java.util.Scanner;

public class AdminSpaceReservationView {
    private final Scanner sc= Util.scanner;
    private final SpaceReservationService spaceReservationService=(SpaceReservationService) ClientProxy.getProxy(SpaceReservationService.class);
    private final ParkingSpaceService parkingSpaceService=(ParkingSpaceService) ClientProxy.getProxy(ParkingSpaceService.class);
    private final UserService userService=(UserService) ClientProxy.getProxy(UserService.class);
    public void start() {
        while (true){
            System.out.println("=========== 车位预约管理 ===========");
            System.out.println("1:查看所有预约");
            System.out.println("2:添加预约");
            System.out.println("3:确认预约");
            System.out.println("4:取消预约");
            System.out.println("5:删除预约");
            System.out.println("0:返回上一级");
            System.out.println("请输入功能编号(0-5):");
            int i = sc.nextInt();
            switch (i){
                case 1:
                    findAll();
                    break;
                case 2:
                    add();
                    break;
                case 3:
                    confirm();
                    break;
                case 4:
                    cancel();
                    break;
                case 5:
                    del();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("输入有误");
                    break;
            }
        }
    }
    //状态: pending-待确认, confirmed-已确认, cancelled-已取消, completed-已完成
    private void del() {
        System.out.println("请输入预约id:");
        int id = sc.nextInt();
        SpaceReservation reservation = spaceReservationService.findById(id);
        if (reservation!=null){
            Result result = spaceReservationService.del(id);
            System.out.println(result.getMsg());
        }else {
            System.out.println("预约不存在");
        }
    }

    private void cancel() {
        System.out.println("请输入预约id:");
        int id = sc.nextInt();
        SpaceReservation reservation = spaceReservationService.findById(id);
        if (reservation!=null){
            if (reservation.getReservationStatus().equals("pending")){
                Result result = spaceReservationService.updateStatus(id, "pending", "cancelled");
                System.out.println(result.getMsg());
            }else {
                System.out.println("该预约已确认或已完成，无法取消");
            }
        }else {
            System.out.println("预约不存在");
        }
    }

    private void confirm() {
        System.out.println("请输入预约id:");
        int id = sc.nextInt();
        SpaceReservation reservation = spaceReservationService.findById(id);
        if (reservation!=null){
            if (reservation.getReservationStatus().equals("pending")){
                Result result = spaceReservationService.updateStatus(id, "pending", "confirmed");
                System.out.println(result.getMsg());
            }else {
                System.out.println("该预约已确认或已完成，无法确认");
            }
        }else {
            System.out.println("预约不存在");
        }
    }

    private void add() {
        System.out.println("=====预约=====");
        System.out.println("请输入车位id:");
        for (ParkingSpace space : parkingSpaceService.findAvailableSpaces()) {
            System.out.println(space);
        }
        int spaceId = sc.nextInt();
        int userId=0;
        while (true){
            System.out.println("请输入用户id:");
            userId = sc.nextInt();
            User user=userService.findById(userId);
            if (user!=null){
                break;
            }else {
                System.out.println("用户不存在");
            }
        }
        System.out.println("请输入预约开始时间:");
        String startTime = sc.next();
        System.out.println("请输入预约结束时间:");
        String endTime = sc.next();
        String reservationStatus="pending";
        SpaceReservation spaceReservation = new SpaceReservation(spaceId, userId, startTime, endTime, reservationStatus);
        Result result=spaceReservationService.add(spaceReservation);
        if(result.getCode()==200){
            Result updated = parkingSpaceService.updateStatus(spaceId, "available", "occupied");
            System.out.println(updated.getMsg());
        }
    }

    private void findAll() {
        List<SpaceReservation> list=spaceReservationService.findAll();
        if(list!=null&&!list.isEmpty()){
            for (SpaceReservation reservation : list) {
                ParkingSpace parkingSpace=parkingSpaceService.findById(reservation.getSpaceId());
                User user=userService.findById(reservation.getUserId());
                String status = switch (reservation.getReservationStatus()) {
                    case "pending" -> "待确认";
                    case "confirmed" -> "已确认";
                    case "cancelled" -> "已取消";
                    case "completed" -> "已完成";
                    default -> "空";
                };
                System.out.println(
                        "预约id:"+reservation.getId()+
                                ",车位编号:"+parkingSpace.getSpaceNumber()+
                                ",使用用户:"+user.getUsername()+
                                ",预约开始时间:"+reservation.getStartTime()+
                                ",预约结束时间:"+reservation.getEndTime()+
                                ",预约状态:"+status+
                                ",预约时间:"+reservation.getCreateTime()
                );
            }
        }else {
            System.out.println("暂无数据");
        }
    }
}
