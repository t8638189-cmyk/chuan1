package com.tjetc.dao.impl;

import com.tjetc.dao.ParkingRecordDao;
import com.tjetc.domain.ParkingRecord;
import com.tjetc.utils.Db;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.SQLException;
import java.util.List;

public class ParkingRecordDaoImpl implements ParkingRecordDao {
    @Override
    public int add(ParkingRecord parkingRecord) throws SQLException {
        return Db.runner.update("insert into parking_record(license_plate,space_id,user_id,entry_time,vehicle_type,payment_status) values(?,?,?,now(),?,0)",
                parkingRecord.getLicensePlate(), parkingRecord.getSpaceId(),
                parkingRecord.getUserId(), parkingRecord.getVehicleType());
    }

    @Override
    public ParkingRecord findById(int id) throws SQLException {
        return Db.runner.query("select * from parking_record where id=?",new BeanHandler<>(ParkingRecord.class,Db.processor),id);
    }
    @Override
    public List<ParkingRecord> findUnpaidRecords(Integer userid) throws SQLException {
        return Db.runner.query("select * from parking_record where payment_status=0 and user_id=?",new BeanListHandler<>(ParkingRecord.class,Db.processor),userid);
    }

    @Override
    public List<ParkingRecord> pageList(int curPage, int pageSize) throws SQLException {
        return Db.runner.query("select * from parking_record limit ?,?",new BeanListHandler<>(ParkingRecord.class,Db.processor),(curPage-1)*pageSize,pageSize);
    }

    @Override
    public List<ParkingRecord> findAll() throws SQLException {
        return Db.runner.query("select * from parking_record",new BeanListHandler<>(ParkingRecord.class,Db.processor));
    }

    @Override
    public int del(int id) throws SQLException {
        return Db.runner.update("delete from parking_record where id=?",id);
    }

    @Override
    public List<ParkingRecord> findByUid(int id) throws SQLException {
        return Db.runner.query("select * from parking_record where user_id=?",new BeanListHandler<>(ParkingRecord.class,Db.processor),id);
    }

    @Override
    public ParkingRecord findBySid(int id) throws SQLException {
        return Db.runner.query("select * from parking_record where space_id=?",new BeanHandler<>(ParkingRecord.class,Db.processor),id);
    }
    @Override
    public int update(ParkingRecord record) throws SQLException {
        return Db.runner.update("update parking_record set exit_time=?,fee=?,payment_status=? where id=?",
                record.getExitTime(),record.getFee(),record.getPaymentStatus(),record.getId());
    }

}
