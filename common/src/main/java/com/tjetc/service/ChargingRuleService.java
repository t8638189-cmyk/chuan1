package com.tjetc.service;

import com.tjetc.domain.ChargingRule;
import com.tjetc.vo.Result;

import java.util.List;

public interface ChargingRuleService {
    List<ChargingRule> findAll();

    Result add(ChargingRule chargingRule);

    Result update(ChargingRule chargingRule);

    Result del(int id);

    ChargingRule findByType(String vehicleType);
}
