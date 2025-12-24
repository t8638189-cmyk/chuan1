package com.tjetc.view.admin;

import com.tjetc.Util.Util;
import com.tjetc.view.admin.parking.*;

import java.util.Scanner;

public class AdminHomeView {
    private final Scanner sc = Util.scanner;

    public void start() {
        while (true) {
            System.out.println("=========== 停车场管理员主界面 ===========");
            System.out.println("1:管理员管理");
            System.out.println("2:用户管理");
            System.out.println("3:停车区域管理");
            System.out.println("4:车位管理");
            System.out.println("5:停车记录管理");
            System.out.println("6:停车场管理");
            System.out.println("7:收费规则管理");
            System.out.println("8:车位预约管理");
            System.out.println("9:优惠券管理");
            System.out.println("0:返回上一级");
            System.out.println("请输入功能编号(0-9)");
            int i = sc.nextInt();
            switch (i) {
                case 1:
                    new AdminManagementView().start();
                    break;
                case 2:
                    new AdminUserManagementView().start();
                    break;
                case 3:
                    new AdminParkingZoneView().start();
                    break;
                case 4:
                    new AdminParkingSpaceView().start();
                    break;
                case 5:
                    new AdminParkingRecordView().start();
                    break;
                case 6:
                    new AdminParkingLotView().start();
                    break;
                case 7:
                    new AdminChargingRuleView().start();
                    break;
                case 8:
                    new AdminSpaceReservationView().start();
                    break;
                case 9:
                    new AdminCouponView().start();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("输入有误!");
                    break;
            }
        }
    }
}
