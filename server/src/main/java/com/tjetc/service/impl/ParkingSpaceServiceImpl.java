package com.tjetc.service.impl;

import com.tjetc.dao.ParkingRecordDao;
import com.tjetc.dao.ParkingSpaceDao;
import com.tjetc.dao.SpaceReservationDao;
import com.tjetc.dao.impl.ParkingRecordDaoImpl;
import com.tjetc.dao.impl.ParkingSpaceDaoImpl;
import com.tjetc.dao.impl.SpaceReservationDaoImpl;
import com.tjetc.domain.ParkingRecord;
import com.tjetc.domain.ParkingSpace;
import com.tjetc.domain.SpaceReservation;
import com.tjetc.service.ParkingSpaceService;
import com.tjetc.vo.Result;

import java.sql.SQLException;
import java.util.List;

public class ParkingSpaceServiceImpl implements ParkingSpaceService {
    private final ParkingSpaceDao parkingSpaceDao = new ParkingSpaceDaoImpl();
    private final ParkingRecordDao parkingRecordDao = new ParkingRecordDaoImpl();
    private final SpaceReservationDao spaceReservationDao = new SpaceReservationDaoImpl();
    @Override
    public List<ParkingSpace> findAll() {
        try {
            return parkingSpaceDao.findAll();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public List<ParkingSpace> findAvailableSpaces() {
        try {
            return parkingSpaceDao.findAvailableSpaces();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public List<ParkingSpace> findByZoneId(int zoneID){
        try {
            return parkingSpaceDao.findByZoneId(zoneID);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public List<ParkingSpace> pageList(int pageNum, int pageSize) {
        try {
            return parkingSpaceDao.pageList(pageNum, pageSize);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Result add(ParkingSpace parkingSpace) {
        Result result = new Result();
        try {
            int rows=parkingSpaceDao.add(parkingSpace);
            if (rows==1){
                result.setCode(200).setMsg("添加成功");
            }else {
                result.setCode(500).setMsg("添加失败");
            }
        } catch (SQLException e) {
            result.setCode(500).setMsg("添加失败");
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public Result update(ParkingSpace parkingSpace) {
        Result result = new Result();
        try {
            int rows = parkingSpaceDao.update(parkingSpace);
            if (rows == 1) {
                result.setCode(200).setMsg("修改成功");
            } else {
                result.setCode(500).setMsg("修改失败");
            }
        } catch (SQLException e) {
            result.setCode(500).setMsg("修改失败");
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public ParkingSpace findById(int id) {
        try {
            return parkingSpaceDao.findById(id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Result updateStatus(int id, String oldStatus, String newStatus) {
        Result result = new Result();
        try {
            int rows=parkingSpaceDao.updateStatus(id,oldStatus,newStatus);
            if (rows == 1) {
                result.setCode(200).setMsg("修改成功");
            } else {
                result.setCode(500).setMsg("修改失败");
            }
        } catch (SQLException e) {
            result.setCode(500).setMsg("修改失败");
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public Result del(int id) {
        Result result = new Result();
        try {
            ParkingRecord parkingRecord=parkingRecordDao.findBySid(id);
            SpaceReservation spaceReservation=spaceReservationDao.findBySid(id);
            if (parkingRecord==null&&spaceReservation==null){
                int rows=parkingSpaceDao.del(id);
                if (rows == 1) {
                    result.setCode(200).setMsg("删除成功");
                } else {
                    result.setCode(500).setMsg("删除失败");
                }
            }else {
                result.setCode(500).setMsg("该车位仍在使用，无法删除");
            }
        } catch (SQLException e) {
            result.setCode(500).setMsg("删除失败");
            throw new RuntimeException(e);
        }
        return result;
    }

}
