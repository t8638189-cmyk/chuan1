package com.tjetc.view.admin.parking;

import com.tjetc.Util.Util;
import com.tjetc.domain.ParkingSpace;
import com.tjetc.domain.ParkingZone;
import com.tjetc.proxy.ClientProxy;
import com.tjetc.service.ParkingSpaceService;
import com.tjetc.service.ParkingZoneService;
import com.tjetc.vo.Result;

import java.util.List;
import java.util.Scanner;

public class AdminParkingSpaceView {
    private final Scanner sc= Util.scanner;
    private final ParkingSpaceService parkingSpaceService=(ParkingSpaceService) ClientProxy.getProxy(ParkingSpaceService.class);
    private final ParkingZoneService parkingZoneService=(ParkingZoneService) ClientProxy.getProxy(ParkingZoneService.class);
    public void start() {
        while (true){
            System.out.println("=========== 车位管理 ===========");
            System.out.println("1:车位分页列表");
            System.out.println("2:添加车位");
            System.out.println("3:修改车位");
            System.out.println("4:删除车位");
            System.out.println("5:所有车位列表");
            System.out.println("6:查看可用车位");
            System.out.println("7:更新车位状态");
            System.out.println("0:返回上一级");
            System.out.println("请输入功能编号(0-7):");
            int i = sc.nextInt();
            switch (i){
                case 1:
                    pageList();
                    break;
                case 2:
                    add();
                    break;
                case 3:
                    update();
                    break;
                case 4:
                    del();
                    break;
                case 5:
                    findAll();
                    break;
                case 6:
                    findAvailable();
                    break;
                case 7:
                    updateStatus();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("输入有误");
                    break;
            }
        }
    }

    private void updateStatus() {
        System.out.println("请输入要修改的车位id");
        int id = sc.nextInt();
        ParkingSpace parkingSpace=parkingSpaceService.findById(id);
        if (parkingSpace!=null){
            System.out.println("该车位当前状态为:");
            String oldStatus = parkingSpace.getStatus();
            System.out.print(oldStatus);
            System.out.println("修改状态为为(available/occupied):");
            String newStatus = sc.next();
            Result result=parkingSpaceService.updateStatus(id,oldStatus,newStatus);
            System.out.println(result.getMsg());

        }else {
            System.out.println("该车位不存在");
        }
    }

    private void findAvailable() {
        List<ParkingSpace> list=parkingSpaceService.findAvailableSpaces();
        if (list!=null&&!list.isEmpty()){
            for (ParkingSpace parkingSpace : list) {
                System.out.println("停车区域id:"+parkingSpace.getId()+",车位编号:"+parkingSpace.getSpaceNumber()+",楼层:"+parkingSpace.getFloor()+",车位类型:"+parkingSpace.getType()+",车位状态:"+parkingSpace.getStatus()+",创建时间:"+parkingSpace.getCreateTime());
            }
        }else {
            System.out.println("暂无数据");
        }
    }

    private void findAll() {
        List<ParkingSpace> list=parkingSpaceService.findAll();
        if (list!=null&&!list.isEmpty()){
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
        }else {
            System.out.println("暂无数据");
        }
    }
    private void del() {
        System.out.println("请输入要删除的车位id:");
        int id = sc.nextInt();
        Result result=parkingSpaceService.del(id);
        System.out.println(result.getMsg());
    }

    private void update() {
        System.out.println("请输入要修改的车位id:");
        int id = sc.nextInt();
        System.out.println("请输入修改后的车位编号:");
        String spaceNumber = sc.next();
        System.out.println("请输入车位所属区域id:");
        int zoneId = sc.nextInt();
        System.out.println("请输入楼层:");
        String floor = sc.next();
        System.out.println("请输入车位类型(regular/vip/disabled):");
        String type = sc.next();
        System.out.println("请输入车位状态(available/occupied):");
        String status = sc.next();
        ParkingSpace parkingSpace = new ParkingSpace(id, spaceNumber, zoneId, floor, type, status);
        Result result=parkingSpaceService.update(parkingSpace);
        System.out.println(result.getMsg());
    }

    private void add() {
        System.out.println("请输入车位编号:");
        String spaceNumber = sc.next();
        List<ParkingZone> list = parkingZoneService.findAll();
        int zoneId;
        if (list!=null&&!list.isEmpty()){
            for (ParkingZone parkingZone : list) {
                System.out.println(parkingZone);
            }
        }else {
            System.out.println("暂无停车区域，请先添加");
            return;
        }
        while (true){
            System.out.println("请输入车位所属区域id:");
            zoneId = sc.nextInt();
            boolean flag = false;
            for (ParkingZone zone : list) {
                if (zone.getId() == zoneId) {
                    flag = true;
                    break;
                }
            }
            if (!flag) {
                System.out.println("停车区域ID不存在");
            } else {
                break;
            }
        }
        System.out.println("请输入楼层:");
        String floor = sc.next();
        System.out.println("请输入车位类型 (regular/vip/disabled):");
        String type = sc.next();
        ParkingSpace parkingSpace = new ParkingSpace(spaceNumber, zoneId, floor, type, "available");
        Result result=parkingSpaceService.add(parkingSpace);
        System.out.println(result.getMsg());
    }

    private void pageList() {
        System.out.println("请输入当前页:");
        int curPage = sc.nextInt();
        System.out.println("请输入每页显示条数:");
        int pageSize = sc.nextInt();
        List<ParkingSpace> list=parkingSpaceService.pageList(curPage,pageSize);
        if (list!=null&&!list.isEmpty()){
            for (ParkingSpace parkingSpace : list) {
                System.out.println(
                        "停车区域id:"+parkingSpace.getId()+
                                ",车位编号:"+parkingSpace.getSpaceNumber()+
                                ",楼层:"+parkingSpace.getFloor()+
                                ",车位类型:"+parkingSpace.getType()+
                                ",车位状态:"+parkingSpace.getStatus()+
                                ",创建时间:"+parkingSpace.getCreateTime());
            }
        }else {
            System.out.println("暂无数据");
        }
    }
}
