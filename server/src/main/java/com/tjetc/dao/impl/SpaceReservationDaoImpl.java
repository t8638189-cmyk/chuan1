package com.tjetc.dao.impl;

import com.tjetc.dao.SpaceReservationDao;
import com.tjetc.domain.SpaceReservation;
import com.tjetc.domain.Vehicle;
import com.tjetc.utils.Db;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

public class SpaceReservationDaoImpl implements SpaceReservationDao {
    @Override
    public SpaceReservation findById(int id) throws SQLException {
        return Db.runner.query("select * from space_reservation where id=?",new BeanHandler<>(SpaceReservation.class,Db.processor),id);
    }

    @Override
    public SpaceReservation findByUid(int id) throws SQLException {
        return Db.runner.query("select * from space_reservation where user_id=?",new BeanHandler<>(SpaceReservation.class,Db.processor),id);
    }

    @Override
    public SpaceReservation findBySid(int id) throws SQLException {
        return Db.runner.query("select * from space_reservation where space_id=?",new BeanHandler<>(SpaceReservation.class,Db.processor),id);
    }

    @Override
    public List<SpaceReservation> findAll() throws SQLException {
        return Db.runner.query("select * from space_reservation",new BeanListHandler<>(SpaceReservation.class,Db.processor));
    }

    @Override
    public int add(SpaceReservation spaceReservation) throws SQLException {
        //转为Date类型
        Date start = Date.valueOf(spaceReservation.getStartTime().formatted("yyyy-MM-dd"));
        Date end = Date.valueOf(spaceReservation.getEndTime().formatted("yyyy-MM-dd"));
        return Db.runner.update("insert into space_reservation (space_id,user_id,start_time,end_time,reservation_status,create_time) values (?,?,?,?,?,now())",
                spaceReservation.getSpaceId(),spaceReservation.getUserId(),start,end,spaceReservation.getReservationStatus());
    }

    @Override
    public int updateStatus(int id, String oldStatus, String newStatus) throws SQLException {
        return Db.runner.update("update space_reservation set reservation_status=? where id=? and reservation_status=?",newStatus,id,oldStatus);
    }

    @Override
    public int del(int id) throws SQLException {
        return Db.runner.update("delete from space_reservation where id=?",id);
    }
}
