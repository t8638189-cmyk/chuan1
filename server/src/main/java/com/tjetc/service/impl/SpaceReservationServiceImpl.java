package com.tjetc.service.impl;

import com.tjetc.dao.SpaceReservationDao;
import com.tjetc.dao.impl.SpaceReservationDaoImpl;
import com.tjetc.domain.SpaceReservation;
import com.tjetc.service.SpaceReservationService;
import com.tjetc.vo.Result;

import java.sql.SQLException;
import java.util.List;

public class SpaceReservationServiceImpl implements SpaceReservationService {
    private final SpaceReservationDao spaceReservationDao=new SpaceReservationDaoImpl();
    @Override
    public List<SpaceReservation> findAll() {
        try {
            return spaceReservationDao.findAll();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Result add(SpaceReservation spaceReservation) {
        Result result = new Result();
        try {
            int rows=spaceReservationDao.add(spaceReservation);
            if (rows == 1) {
                result.setCode(200).setMsg("添加成功!");
            } else {
                result.setCode(500).setMsg("添加失败!");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public SpaceReservation findById(int id) {
        try {
            return spaceReservationDao.findById(id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Result updateStatus(int id, String oldStatus, String newStatus) {
        Result result = new Result();
        try {
            int rows=spaceReservationDao.updateStatus(id,oldStatus,newStatus);
            if (rows == 1) {
                result.setCode(200).setMsg("更新成功!");
            } else {
                result.setCode(500).setMsg("更新失败!");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public Result del(int id) {
        Result result = new Result();
        try {
            int rows=spaceReservationDao.del(id);
            if (rows == 1) {
                result.setCode(200).setMsg("删除成功!");
            } else {
                result.setCode(500).setMsg("删除失败!");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return result;
    }
}
