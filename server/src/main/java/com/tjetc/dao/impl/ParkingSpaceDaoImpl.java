package com.tjetc.dao.impl;

import com.tjetc.dao.ParkingSpaceDao;
import com.tjetc.domain.ParkingSpace;
import com.tjetc.utils.Db;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;
import org.apache.commons.dbutils.handlers.ScalarHandler;

import java.sql.SQLException;
import java.util.List;

public class ParkingSpaceDaoImpl implements ParkingSpaceDao {
    @Override
    public int countAvailableByZoneId(int zoneId) throws SQLException {
        return Db.runner.query(
                "select count(*) from parking_space where zone_id=? and status='available'",
                new ScalarHandler<Long>(),
                zoneId
        ).intValue();
    }

    @Override
    public int countTotalByZoneId(int zoneId) throws SQLException {
        return Db.runner.query(
                "select count(*) from parking_space where zone_id=?",
                new ScalarHandler<Long>(),
                zoneId
        ).intValue();
    }

    @Override
    public List<ParkingSpace> findAll() throws SQLException {
        return Db.runner.query("select id, space_number as spaceNumber, zone_id as zoneId, floor, type, status, create_time as createTime from parking_space",
                new BeanListHandler<>(ParkingSpace.class,Db.processor));
    }
    @Override
    public List<ParkingSpace> findAvailableSpaces() throws SQLException {
        return Db.runner.query("select * from parking_space where status='available'",new BeanListHandler<>(ParkingSpace.class,Db.processor));
    }
    @Override
    public List<ParkingSpace> findByZoneId(int id) throws SQLException {
        return Db.runner.query("select * from parking_space where zone_id=?",
                new BeanListHandler<>(ParkingSpace.class,Db.processor), id);
    }
    @Override
    public List<ParkingSpace> pageList(int pageNum,int pageSize) throws SQLException {
        int offset=(pageNum-1)*pageSize;
        return Db.runner.query("select * from parking_space limit ?,?",new BeanListHandler<>(ParkingSpace.class,Db.processor),offset,pageSize);
    }

    @Override
    public int add(ParkingSpace parkingSpace) throws SQLException {
        return Db.runner.update("insert into parking_space (space_number,zone_id,floor,type,status,create_time) values (?,?,?,?,?,now())",
                parkingSpace.getSpaceNumber(),parkingSpace.getZoneId(),parkingSpace.getFloor(),parkingSpace.getType(),parkingSpace.getStatus());
    }

    @Override
    public int update(ParkingSpace parkingSpace) throws SQLException {
        return Db.runner.update("update parking_space set space_number=?,zone_id=?,floor=?,type=?,status=? where id=?",
                parkingSpace.getSpaceNumber(),parkingSpace.getZoneId(),parkingSpace.getFloor(),
                parkingSpace.getType(),parkingSpace.getStatus(),parkingSpace.getId());
    }

    @Override
    public ParkingSpace findById(int id) throws SQLException {
        return Db.runner.query("select * from parking_space where id=?",new BeanHandler<>(ParkingSpace.class,Db.processor),id);
    }

    @Override
    public int updateStatus(int id, String oldStatus, String newStatus) throws SQLException {
        return Db.runner.update("update parking_space set status=? where id=? and status=?",newStatus,id,oldStatus);
    }

    @Override
    public int del(int id) throws SQLException {
        return Db.runner.update("delete from parking_space where id=?",id);
    }
}
