package com.tjetc.dao.impl;

import com.tjetc.dao.ParkingLotDao;
import com.tjetc.domain.ParkingLot;
import com.tjetc.domain.ParkingZone;
import com.tjetc.utils.Db;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.SQLException;
import java.util.List;

public class ParkingLotDaoImpl implements ParkingLotDao {
    @Override
    public void updateSpaces(ParkingLot parkingLot) throws SQLException {
        Db.runner.update("update parking_lot set total_spaces=?,available_spaces=? where id=?",parkingLot.getTotalSpaces(),parkingLot.getAvailableSpaces(),parkingLot.getId());
    }

    @Override
    public int del(int id) throws SQLException {
        return Db.runner.update("delete from parking_lot where id=?",id);
    }

    @Override
    public List<ParkingLot> findAll() throws SQLException {
        return Db.runner.query("select * from parking_lot",new BeanListHandler<>(ParkingLot.class,Db.processor));
    }

    @Override
    public int add(ParkingLot parkingLot) throws SQLException {
        return Db.runner.update("insert into parking_lot (name,address,total_spaces,available_spaces,create_time) values (?,?,?,?,now())", parkingLot.getName(), parkingLot.getAddress(), parkingLot.getTotalSpaces(), parkingLot.getAvailableSpaces());
    }

    @Override
    public int update(int id, String name, String address) throws SQLException {
        return Db.runner.update("update parking_lot set name=?,address=? where id=?",name,address,id);
    }

    @Override
    public List<ParkingZone> findZonesByLotId(int lotId) throws SQLException {
        return Db.runner.query("select * from parking_zone where lot_id=?", 
                new BeanListHandler<>(ParkingZone.class, Db.processor), lotId);
    }

    @Override
    public ParkingLot findById(int lotId) throws SQLException {
        return Db.runner.query("select * from parking_lot where id=?",new BeanHandler<>(ParkingLot.class,Db.processor),lotId);
    }
}
