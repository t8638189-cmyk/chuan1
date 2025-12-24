package com.tjetc.dao;

import com.tjetc.domain.ChargingRule;

import java.sql.SQLException;
import java.util.List;

public interface ChargingRuleDao {
    List<ChargingRule> findAll() throws SQLException;

    ChargingRule findByType(String vehicleType) throws SQLException;

    int add(ChargingRule chargingRule) throws SQLException;

    int update(ChargingRule chargingRule) throws SQLException;

    ChargingRule findById(int id) throws SQLException;

    int del(int id) throws SQLException;
}
