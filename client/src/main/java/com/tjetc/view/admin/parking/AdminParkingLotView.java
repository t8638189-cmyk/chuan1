package com.tjetc.view.admin.parking;

import com.tjetc.Util.Util;
import com.tjetc.domain.ParkingLot;
import com.tjetc.proxy.ClientProxy;
import com.tjetc.service.ParkingLotService;
import com.tjetc.vo.Result;

import java.util.List;
import java.util.Scanner;

public class AdminParkingLotView {
    private final Scanner sc= Util.scanner;
    private final ParkingLotService parkingLotService=(ParkingLotService) ClientProxy.getProxy(ParkingLotService.class);
    public void start() {
        while (true){
            System.out.println("=========== 停车场管理 ===========");
            System.out.println("1:查看所有停车场");
            System.out.println("2:添加停车场");
            System.out.println("3:修改停车场");
            System.out.println("4:删除停车场");
            System.out.println("0:返回上一级");
            System.out.println("请输入功能编号(0-4):");
            int i = sc.nextInt();
            switch (i){
                case 1:
                    findAll();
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
                case 0:
                    return;
                default:
                    System.out.println("输入有误");
                    break;
            }
        }
    }

    private void del() {
        System.out.println("请输入要删除的停车场id:");
        int id = sc.nextInt();
        Result result=parkingLotService.del(id);
        System.out.println(result.getMsg());
    }

    private void update() {
        System.out.println("请输入要修改的停车场id:");
        int id = sc.nextInt();
        System.out.println("请输入新的停车场名称:");
        String name = sc.next();
        System.out.println("请输入新的停车场地址:");
        String address = sc.next();
        Result result=parkingLotService.update(id,name,address);
        System.out.println(result.getMsg());
    }

    private void add() {
        System.out.println("请输入停车场名称:");
        String name = sc.next();
        System.out.println("请输入停车场地址:");
        String address = sc.next();
        ParkingLot parkingLot = new ParkingLot(name, address, 0,0);
        Result result = parkingLotService.add(parkingLot);
        System.out.println(result.getMsg());
    }

    private void findAll() {
        List<ParkingLot> list=parkingLotService.findAll();
        if (list!=null&&!list.isEmpty()){
            for (ParkingLot parkingLot : list) {
                System.out.println(
                        "停车场id:"+parkingLot.getId()+
                                ",停车场名称:"+parkingLot.getName()+
                                ",停车场地址:"+parkingLot.getAddress()+
                                ",总车位数:"+parkingLot.getTotalSpaces()+
                                ",可用车位数:"+parkingLot.getAvailableSpaces()+
                                ",创建时间:"+parkingLot.getCreateTime()
                );
            }
        }else {
            System.out.println("暂无数据");
        }
    }
}
