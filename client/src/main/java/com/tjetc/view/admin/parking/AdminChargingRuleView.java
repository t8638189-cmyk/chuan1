package com.tjetc.view.admin.parking;

import com.tjetc.Util.Util;
import com.tjetc.domain.ChargingRule;
import com.tjetc.proxy.ClientProxy;
import com.tjetc.service.ChargingRuleService;
import com.tjetc.vo.Result;

import java.util.List;
import java.util.Scanner;

public class AdminChargingRuleView {
    private final Scanner sc= Util.scanner;
    private final ChargingRuleService chargingRuleService=(ChargingRuleService) ClientProxy.getProxy(ChargingRuleService.class);
    public void start() {
        while (true){
            System.out.println("=========== 收费规则管理 ===========");
            System.out.println("1:查看所有收费规则");
            System.out.println("2:添加收费规则");
            System.out.println("3:修改收费规则");
            System.out.println("4:删除收费规则");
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
        System.out.println("请输入要删除的规则id:");
        int id = sc.nextInt();
        Result result=chargingRuleService.del(id);
        System.out.println(result.getMsg());
    }

    private void update() {
        System.out.println("请输入要修改的收费规则id:");
        int id = sc.nextInt();
        System.out.println("请输入新的车辆类型:");
        String vehicleType = sc.next();
        System.out.println("请输入新的基础费用:");
        double baseFee = sc.nextDouble();
        System.out.println("请输入每小时费用:");
        double hourlyFee = sc.nextDouble();
        System.out.println("请输入免费时长(按分钟):");
        int freeMinutes = sc.nextInt();
        System.out.println("请输入每日最高费用:");
        double dailyMax = sc.nextDouble();
        System.out.println("请输入状态(0-禁用 1-启用):");
        int status = sc.nextInt();
        ChargingRule chargingRule = new ChargingRule(id, vehicleType, baseFee, hourlyFee, freeMinutes, dailyMax, status);
        Result result=chargingRuleService.update(chargingRule);
        System.out.println(result.getMsg());
    }

    private void add() {
        System.out.println("请输入车辆类型:");
        String vehicleType = sc.next();
        System.out.println("请输入基础费用:");
        double baseFee = sc.nextDouble();
        System.out.println("请输入每小时费用:");
        double hourlyFee = sc.nextDouble();
        System.out.println("请输入免费时长(按分钟):");
        int freeMinutes = sc.nextInt();
        System.out.println("请输入每日最高费用:");
        double dailyMax = sc.nextDouble();
        System.out.println("请输入状态(0-禁用 1-启用):");
        int status = sc.nextInt();
        ChargingRule chargingRule = new ChargingRule(vehicleType, baseFee, hourlyFee, freeMinutes, dailyMax, status);
        Result result=chargingRuleService.add(chargingRule);
        System.out.println(result.getMsg());
    }

    private void findAll() {
        List<ChargingRule> list=chargingRuleService.findAll();
        if (list!=null&&!list.isEmpty()){
            for (ChargingRule chargingRule : list) {
                System.out.println(
                        "规则id:"+chargingRule.getId()+
                                ",车辆类型:"+chargingRule.getVehicleType()+
                                ",基础费用:"+chargingRule.getBaseFee()+
                                ",每小时费用:"+chargingRule.getHourlyFee()+
                                ",免费时长(分钟):"+chargingRule.getFreeMinutes()+
                                ",每日封顶:"+chargingRule.getDailyMax()+
                                ",状态:"+(chargingRule.getStatus()==1?"已启用":"禁用中")
                );
            }
        }else {
            System.out.println("暂无数据");
        }
    }
}
