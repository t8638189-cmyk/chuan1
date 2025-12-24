package com.tjetc.service;

import com.tjetc.domain.Coupon;
import com.tjetc.vo.Result;

import java.util.List;

public interface CouponService {
    List<Coupon> findAll();

    List<Coupon> findActiveOnes();

    Result add(Coupon coupon);

    Coupon findById(int id);

    Result update(Coupon coupon);

    Result del(int id);
}
