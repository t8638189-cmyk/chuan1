package com.tjetc.service;

import com.tjetc.domain.CouponUser;
import com.tjetc.vo.Result;

import java.util.List;

public interface CouponUserService {
    Result grant(int couponId, int userId);

    List<CouponUser> findByUid(Integer userId);
}
