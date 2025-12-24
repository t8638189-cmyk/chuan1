package com.tjetc.service.impl;

import com.tjetc.dao.ParkingSpaceDao;
import com.tjetc.dao.ParkingZoneDao;
import com.tjetc.dao.impl.ParkingSpaceDaoImpl;
import com.tjetc.dao.impl.ParkingZoneDaoImpl;
import com.tjetc.domain.ParkingSpace;
import com.tjetc.domain.ParkingZone;
import com.tjetc.service.ParkingZoneService;
import com.tjetc.vo.Result;

import java.sql.SQLException;
import java.util.List;

public class ParkingZoneServiceImpl implements ParkingZoneService {
    private ParkingZoneDao parkingZoneDao=new ParkingZoneDaoImpl();
    private ParkingSpaceDao parkingSpaceDao=new ParkingSpaceDaoImpl();
    
    @Override
    public ParkingZone findDetailById(int zoneId) {
        try {
            // 1. 查询区域基本信息
            ParkingZone zone = parkingZoneDao.findById(zoneId);
            if (zone == null) return null;

            // 2. 查询该区域的所有车位
            List<ParkingSpace> spaces = parkingZoneDao.findSpacesByZoneId(zoneId);
            zone.setSpaces(spaces);

            // 3. 统计车位数据
            int totalSpaces = parkingSpaceDao.countTotalByZoneId(zoneId);
            int availableSpaces = parkingSpaceDao.countAvailableByZoneId(zoneId);
            zone.setTotalSpaces(totalSpaces);
            zone.setAvailableSpaces(availableSpaces);

            return zone;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public List<ParkingZone> findAll() {
        try {
            List<ParkingZone> zones = parkingZoneDao.findAll();
            // 为每个区域计算总车位数和可用车位数
            for (ParkingZone zone : zones) {
                int totalSpaces = parkingSpaceDao.countTotalByZoneId(zone.getId());
                int availableSpaces = parkingSpaceDao.countAvailableByZoneId(zone.getId());
                zone.setTotalSpaces(totalSpaces);
                zone.setAvailableSpaces(availableSpaces);
                parkingZoneDao.updateSpaces(zone);
            }
            return zones;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ParkingZone> pageList(int curPage, int pageSize) {
        try {
            return parkingZoneDao.pageList(curPage,pageSize);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Result add(ParkingZone parkingZone) {
        Result result = new Result();
        try {
            String name = parkingZone.getName();
            ParkingZone park=parkingZoneDao.findByName(name);
            if(park!=null){
                result.setCode(200).setMsg("该停车区域已存在,无法添加");
            }else {
                int rows=parkingZoneDao.add(parkingZone);
                if (rows==1){
                    result.setCode(200).setMsg("添加成功");
                }else {
                    result.setCode(500).setMsg("添加失败");
                }
            }
        } catch (SQLException e) {
            result.setCode(500).setMsg("添加失败");
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public Result update(ParkingZone parkingZone) {
        Result result = new Result();
        try {
            ParkingZone byName = parkingZoneDao.findByName(parkingZone.getName());
            if(byName!=null){
                result.setCode(500).setMsg("该区域已存在");
            }else {
                int rows=parkingZoneDao.update(parkingZone);
                if (rows==1){
                    result.setCode(200).setMsg("修改成功");
                }else {
                    result.setCode(500).setMsg("修改失败");
                }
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
            List<ParkingSpace> list = parkingSpaceDao.findByZoneId(id);
            if (list!=null&&!list.isEmpty()){
                result.setCode(500).setMsg("该区域内存在车位信息，无法删除");
            }else {
                int rows=parkingZoneDao.del(id);
                if (rows==1){
                    result.setCode(200).setMsg("删除成功");
                }else {
                    result.setCode(500).setMsg("删除失败");
                }
            }
        } catch (SQLException e) {
            result.setCode(500).setMsg("删除失败");
            throw new RuntimeException(e);
        }
        return result;
    }
}
