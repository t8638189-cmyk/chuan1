package com.tjetc.dao.impl;

import com.tjetc.dao.MonthlyRentalDao;
import com.tjetc.domain.MonthlyRental;
import com.tjetc.domain.Vehicle;
import com.tjetc.utils.Db;
import org.apache.commons.dbutils.handlers.BeanHandler;

import java.sql.SQLException;

public class MonthlyRentalDaoImpl implements MonthlyRentalDao {
    @Override
    public MonthlyRental findById(int id) throws SQLException {
        return Db.runner.query("select * from monthly_rental where id=?",new BeanHandler<>(MonthlyRental.class,Db.processor),id);
    }

    @Override
    public MonthlyRental findByUid(int id) throws SQLException {
        return Db.runner.query("select * from monthly_rental where user_id=?",new BeanHandler<>(MonthlyRental.class,Db.processor),id);
    }
}
