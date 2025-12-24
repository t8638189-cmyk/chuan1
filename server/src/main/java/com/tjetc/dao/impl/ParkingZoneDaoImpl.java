package com.tjetc.dao.impl;

import com.tjetc.dao.ParkingZoneDao;
import com.tjetc.domain.ParkingSpace;
import com.tjetc.domain.ParkingZone;
import com.tjetc.utils.Db;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.SQLException;
import java.util.List;

public class ParkingZoneDaoImpl implements ParkingZoneDao {
    @Override
    public void updateSpaces(ParkingZone parkingZone) throws SQLException {
        Db.runner.update("update parking_zone set total_spaces=?,available_spaces=? where id=?",parkingZone.getTotalSpaces(),parkingZone.getAvailableSpaces(),parkingZone.getId());
    }

    @Override
    public List<ParkingZone> findByLotId(int id) throws SQLException {
        return Db.runner.query("select * from parking_zone where lot_id=?",
                new BeanListHandler<>(ParkingZone.class, Db.processor), id);
    }


    @Override
    public List<ParkingSpace> findSpacesByZoneId(int zoneId) throws SQLException {
        return Db.runner.query("select * from parking_space where zone_id=?", 
                new BeanListHandler<>(ParkingSpace.class, Db.processor), zoneId);
    }

    @Override
    public ParkingZone findById(int id) throws SQLException {
        return Db.runner.query("select * from parking_zone where id=?", 
                new BeanHandler<>(ParkingZone.class, Db.processor), id);
    }

    @Override
    public List<ParkingZone> findAll() throws SQLException {
        return Db.runner.query("select * from parking_zone",new BeanListHandler<>(ParkingZone.class,Db.processor));
    }

    @Override
    public List<ParkingZone> pageList(int curPage, int pageSize) throws SQLException {
        return Db.runner.query("select * from parking_zone limit ?,?",new BeanListHandler<>(ParkingZone.class,Db.processor),(curPage-1)*pageSize,pageSize);
    }

    @Override
    public ParkingZone findByName(String name) throws SQLException {
        return Db.runner.query("select * from parking_zone where name=?",new BeanHandler<>(ParkingZone.class,Db.processor),name);
    }

    @Override
    public int add(ParkingZone parkingZone) throws SQLException {
        return Db.runner.update("insert into parking_zone (lot_id,name,total_spaces,available_spaces) values (?,?,?,?)",
                parkingZone.getLotId(),parkingZone.getName(),parkingZone.getTotalSpaces(),parkingZone.getAvailableSpaces());
    }

    @Override
    public int update(ParkingZone parkingZone) throws SQLException {
        return Db.runner.update("update parking_zone set lot_id=?,name=?,total_spaces=?,available_spaces=? where id=?",
                parkingZone.getLotId(),parkingZone.getName(),parkingZone.getTotalSpaces(),parkingZone.getAvailableSpaces(),parkingZone.getId());
    }

    @Override
    public int del(int id) throws SQLException {
        return Db.runner.update("delete from parking_zone where id=?",id);
    }
}
