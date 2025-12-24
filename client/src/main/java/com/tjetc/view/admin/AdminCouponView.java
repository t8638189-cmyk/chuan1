package com.tjetc.view.admin;

import com.tjetc.Util.Util;
import com.tjetc.domain.Coupon;
import com.tjetc.proxy.ClientProxy;
import com.tjetc.service.CouponService;
import com.tjetc.service.CouponUserService;
import com.tjetc.vo.Result;

import java.util.List;

public class AdminCouponView {
    private final CouponService couponService = (CouponService) ClientProxy.getProxy(CouponService.class);
    private final CouponUserService couponUserService =(CouponUserService) ClientProxy.getProxy(CouponUserService.class);
 public void start() {
            while (true) {
                System.out.println("=========== 优惠券管理 ===========");
                System.out.println("1:查看所有优惠券");
                System.out.println("2:查看有效优惠券");
                System.out.println("3:添加优惠券");
                System.out.println("4:修改优惠券");
                System.out.println("5:删除优惠券");
                System.out.println("6:发放优惠券");
                System.out.println("0:返回上一级");
                System.out.println("请输入功能编号(0-6):");
                int i = Util.scanner.nextInt();
                switch (i) {
                    case 1:
                        list();
                        break;
                    case 2:
                        listActive();
                        break;
                    case 3:
                        add();
                        break;
                    case 4:
                        update();
                        break;
                    case 5:
                        del();
                        break;
                    case 6:
                        grant();
                        break;
                    case 0:
                        return;
                    default:
                        System.out.println("输入错误，请重新输入");
                }
            }
        }

    private void grant() {
        System.out.println("=========== 发放优惠券 ===========");
        System.out.println("=========== 有效优惠券列表 ===========");
        List<Coupon> list = couponService.findActiveOnes();
        if (list != null && !list.isEmpty()) {
            for (Coupon coupon : list) {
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
        } else {
            System.out.println("暂无有效优惠券");
        }
        System.out.println("请输入优惠券ID:");
        int couponId=Util.scanner.nextInt();
        System.out.println("请输入要发给的用户Id");
        int userId=Util.scanner.nextInt();
       Result result=couponUserService.grant(couponId,userId);
        System.out.println(result.getMsg());
    }

    private void add() {
        System.out.println("=========== 添加优惠券 ===========");
        System.out.println("请输入优惠码:");
        String code = Util.scanner.next();
        System.out.println("请输入优惠券类型(discount-折扣, deduction-满减):");
        String couponType = Util.scanner.next();

        double discountRate = 0;
        double deductionAmount = 0;

        if ("discount".equals(couponType)) {
            System.out.println("请输入折扣率(0-1之间的小数,如0.9表示9折):");
            discountRate = Util.scanner.nextDouble();
        } else if ("deduction".equals(couponType)) {
            System.out.println("请输入满减金额:");
            deductionAmount = Util.scanner.nextDouble();
        }

        System.out.println("请输入最低消费金额:");
        double minAmount = Util.scanner.nextDouble();
        System.out.println("请输入有效期开始日期(格式:2025-01-01):");
        String startDate = Util.scanner.next();
        System.out.println("请输入有效期结束日期(格式:2025-12-31):");
        String endDate = Util.scanner.next();
        System.out.println("请输入状态(0-禁用 1-启用):");
        int status = Util.scanner.nextInt();

        Coupon coupon = new Coupon();
        coupon.setCode(code);
        coupon.setCouponType(couponType);
        coupon.setDiscountRate(discountRate);
        coupon.setDeductionAmount(deductionAmount);
        coupon.setMinAmount(minAmount);
        coupon.setStartDate(startDate);
        coupon.setEndDate(endDate);
        coupon.setStatus(status);


        Result result = couponService.add(coupon);
        System.out.println(result.getMsg());

    }

    private void list() {
            System.out.println("=========== 优惠券列表 ===========");
                List<Coupon> list = couponService.findAll();
                if (list != null && !list.isEmpty()) {
                    for (Coupon coupon : list) {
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
                } else {
                    System.out.println("暂无优惠券数据");
                }
        }
    private void listActive() {
        System.out.println("=========== 有效优惠券列表 ===========");
            List<Coupon> list = couponService.findActiveOnes();
            if (list != null && !list.isEmpty()) {
                for (Coupon coupon : list) {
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
            } else {
                System.out.println("暂无有效优惠券");
            }
    }
    private void update() {
        System.out.println("=========== 修改优惠券 ===========");
        list();
        System.out.println("请输入要修改的优惠券ID:");
        int id = Util.scanner.nextInt();

            Coupon coupon = couponService.findById(id);
            if (coupon == null) {
                System.out.println("该优惠券不存在");
                return;
            }

            System.out.println("请输入优惠码(当前:" + coupon.getCode() + "):");
            String code = Util.scanner.next();
            System.out.println("请输入优惠券类型(当前:" + coupon.getCouponType() + "):");
            String couponType = Util.scanner.next();

            double discountRate = 0;
            double deductionAmount = 0;

            if ("discount".equals(couponType)) {
                System.out.println("请输入折扣率(当前:" + coupon.getDiscountRate() + "):");
                discountRate = Util.scanner.nextDouble();
            } else if ("deduction".equals(couponType)) {
                System.out.println("请输入满减金额(当前:" + coupon.getDeductionAmount() + "):");
                deductionAmount = Util.scanner.nextDouble();
            }

            System.out.println("请输入最低消费金额(当前:" + coupon.getMinAmount() + "):");
            double minAmount = Util.scanner.nextDouble();
            System.out.println("请输入有效期开始日期(当前:" + coupon.getStartDate() + "):");
            String startDate = Util.scanner.next();
            System.out.println("请输入有效期结束日期(当前:" + coupon.getEndDate() + "):");
            String endDate = Util.scanner.next();
            System.out.println("请输入状态(当前:" + coupon.getStatus() + ",0-禁用 1-启用):");
            int status = Util.scanner.nextInt();

            coupon.setCode(code);
            coupon.setCouponType(couponType);
            coupon.setDiscountRate(discountRate);
            coupon.setDeductionAmount(deductionAmount);
            coupon.setMinAmount(minAmount);
            coupon.setStartDate(startDate);
            coupon.setEndDate(endDate);
            coupon.setStatus(status);

            Result result = couponService.update(coupon);
            System.out.println(result.getMsg());

    }

    private void del() {
        System.out.println("=========== 删除优惠券 ===========");
        list();
        System.out.println("请输入要删除的优惠券ID:");
        int id = Util.scanner.nextInt();

            Result result = couponService.del(id);
            System.out.println(result.getMsg());

    }
}
