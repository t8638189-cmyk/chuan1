package com.tjetc.dao.impl;

import com.tjetc.dao.ChargingRuleDao;
import com.tjetc.domain.ChargingRule;
import com.tjetc.utils.Db;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.SQLException;
import java.util.List;

public class ChargingRuleDaoImpl implements ChargingRuleDao {
    @Override
    public List<ChargingRule> findAll() throws SQLException {
        return Db.runner.query("select * from charging_rule",new BeanListHandler<>(ChargingRule.class,Db.processor));
    }

    @Override
    public ChargingRule findByType(String vehicleType) throws SQLException {
        return Db.runner.query("select * from charging_rule where Vehicle_type=?",new BeanHandler<>(ChargingRule.class,Db.processor),vehicleType);
    }

    @Override
    public int add(ChargingRule chargingRule) throws SQLException {
        return Db.runner.update("insert into charging_rule (vehicle_type,base_fee,hourly_fee,free_minutes,daily_max,status) values (?,?,?,?,?,?)",
                chargingRule.getVehicleType(),chargingRule.getBaseFee(),chargingRule.getHourlyFee(),chargingRule.getFreeMinutes(),chargingRule.getDailyMax(),chargingRule.getStatus());
    }

    @Override
    public int update(ChargingRule chargingRule) throws SQLException {
        return Db.runner.update("update charging_rule set vehicle_type=?,base_fee=?,hourly_fee=?,free_minutes=?,daily_max=?,status=? where id=?",
                chargingRule.getVehicleType(),chargingRule.getBaseFee(),chargingRule.getHourlyFee(),chargingRule.getFreeMinutes(),chargingRule.getDailyMax(),chargingRule.getStatus(),chargingRule.getId());
    }

    @Override
    public ChargingRule findById(int id) throws SQLException {
        return Db.runner.query("select * from charging_rule where id=?",new BeanHandler<>(ChargingRule.class,Db.processor),id);
    }

    @Override
    public int del(int id) throws SQLException {
        return Db.runner.update("delete from charging_rule where id=?",id);
    }
}
