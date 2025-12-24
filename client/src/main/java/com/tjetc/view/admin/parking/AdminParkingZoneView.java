package com.tjetc.view.admin.parking;

import com.tjetc.Util.Util;
import com.tjetc.domain.ParkingZone;
import com.tjetc.domain.ParkingLot;
import com.tjetc.proxy.ClientProxy;
import com.tjetc.service.ParkingLotService;
import com.tjetc.service.ParkingZoneService;
import com.tjetc.vo.Result;

import java.util.List;
import java.util.Scanner;

public class AdminParkingZoneView {
    private final Scanner sc= Util.scanner;
    private final ParkingZoneService parkingZoneService=(ParkingZoneService) ClientProxy.getProxy(ParkingZoneService.class);
    private final ParkingLotService parkingLotService=(ParkingLotService) ClientProxy.getProxy(ParkingLotService.class);
    public void start(){
        while (true){
            System.out.println("=========== 停车区域管理 ===========");
            System.out.println("1:停车区域分页列表");
            System.out.println("2:添加停车区域");
            System.out.println("3:修改停车区域");
            System.out.println("4:删除停车区域");
            System.out.println("5:所有停车区域列表");
            System.out.println("0:返回上一级");
            System.out.println("请输入功能编号(0-5):");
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
                case 0:
                    return;
                default:
                    System.out.println("输入有误!");
                    break;
            }
        }
    }

    private void findAll() {
        List<ParkingZone> list=parkingZoneService.findAll();
        if (list!=null&&!list.isEmpty()){
            for (ParkingZone parkingZone : list) {
                ParkingLot parkingLot =parkingLotService.findDetailById(parkingZone.getLotId());
                System.out.println(
                        "停车区域id:"+parkingZone.getId()+
                                ",停车区域名称:"+parkingZone.getName()+
                                ",所属停车场:"+parkingLot.getName()+
                                ",停车场地址:"+parkingLot.getAddress()+
                                ",总车位数:"+parkingZone.getTotalSpaces()+
                                ",可用车位数:"+parkingZone.getAvailableSpaces()
                );
            }
        }else {
            System.out.println("暂无数据");
        }
    }

    private void del() {
        System.out.println("请输入要删除的区域id:");
        int id = sc.nextInt();
        Result result=parkingZoneService.del(id);
        System.out.println(result.getMsg());
    }

    private void update() {
        System.out.println("请输入要修改的停车区域id:");
        int id = sc.nextInt();
        System.out.println("请输入所属停车场ID:");
        int lotId = sc.nextInt();
        System.out.println("请输入修改后的名称:");
        String name = sc.next();
        System.out.println("请输入总车位数:");
        int total = sc.nextInt();
        System.out.println("请输入可用车位数:");
        int available = sc.nextInt();
        ParkingZone parkingZone = new ParkingZone(id, lotId, name, total, available);
        Result result=parkingZoneService.update(parkingZone);
        System.out.println(result.getMsg());
    }

    private void add() {
        System.out.println("请输入所属停车场ID:");
        int lotId = sc.nextInt();
        System.out.println("请输入停车区域名称:");
        String name = sc.next();
        System.out.println("请输入总车位数:");
        int total = sc.nextInt();
        System.out.println("请输入可用车位数:");
        int available = sc.nextInt();
        ParkingZone parkingZone = new ParkingZone(lotId, name, total, available);
        Result result=parkingZoneService.add(parkingZone);
        System.out.println(result.getMsg());
    }

    private void pageList() {
        System.out.println("请输入当前页:");
        int curPage = sc.nextInt();
        System.out.println("请输入每页显示的条数:");
        int pageSize = sc.nextInt();
        List<ParkingZone> list=parkingZoneService.pageList(curPage,pageSize);
        if (list!=null&&!list.isEmpty()){
            for (ParkingZone parkingZone : list) {
                ParkingLot parkingLot =parkingLotService.findDetailById(parkingZone.getLotId());
                System.out.println(
                        "停车区域id:"+parkingZone.getId()+
                                ",停车区域名称:"+parkingZone.getName()+
                                ",所属停车场:"+parkingLot.getName()+
                                ",停车场地址:"+parkingLot.getAddress()+
                                ",总车位数:"+parkingZone.getTotalSpaces()+
                                ",可用车位数:"+parkingZone.getAvailableSpaces()
                );
            }
        }else {
            System.out.println("暂无数据");
        }
    }

}
