package com.tjetc.dao.impl;

import com.tjetc.dao.VehicleDao;
import com.tjetc.domain.Vehicle;
import com.tjetc.utils.Db;
import org.apache.commons.dbutils.handlers.BeanHandler;

import java.sql.SQLException;

public class VehicleDaoImpl implements VehicleDao {

    @Override
    public Vehicle findById(int id) throws SQLException {
        return Db.runner.query("select * from vehicle where id=?",new BeanHandler<>(Vehicle.class,Db.processor),id);
    }

    @Override
    public Vehicle findByUid(int id) throws SQLException {
        return Db.runner.query("select * from vehicle where user_id=?",new BeanHandler<>(Vehicle.class,Db.processor),id);
    }

    @Override
    public int add(Vehicle vehicle) throws SQLException {
        return Db.runner.update("insert into vehicle(license_plate,owner_name,phone,vehicle_type,color,user_id) values(?,?,?,?,?,?)",
                vehicle.getLicensePlate(),vehicle.getOwnerName(),vehicle.getPhone(),vehicle.getVehicleType(),vehicle.getColor(),vehicle.getUserId());
    }

    @Override
    public Vehicle findByPlate(String licensePlate) throws SQLException {
        return Db.runner.query("select * from vehicle where license_plate=?",new BeanHandler<>(Vehicle.class,Db.processor),licensePlate);
    }
}
