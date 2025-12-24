package com.tjetc.service.impl;

import com.tjetc.dao.ParkingLotDao;
import com.tjetc.dao.ParkingSpaceDao;
import com.tjetc.dao.ParkingZoneDao;
import com.tjetc.dao.impl.ParkingLotDaoImpl;
import com.tjetc.dao.impl.ParkingSpaceDaoImpl;
import com.tjetc.dao.impl.ParkingZoneDaoImpl;
import com.tjetc.domain.ParkingLot;
import com.tjetc.domain.ParkingSpace;
import com.tjetc.domain.ParkingZone;
import com.tjetc.service.ParkingLotService;
import com.tjetc.vo.Result;

import java.sql.SQLException;
import java.util.List;

public class ParkingLotServiceImpl implements ParkingLotService {
    private final ParkingLotDao parkingLotDao=new ParkingLotDaoImpl();
    private final ParkingZoneDao parkingZoneDao = new ParkingZoneDaoImpl();
    private final ParkingSpaceDao parkingSpaceDao = new ParkingSpaceDaoImpl();

    @Override
    public ParkingLot findDetailById(int lotId) {
        try {
            // 1. 查询停车场基本信息
            ParkingLot lot = parkingLotDao.findById(lotId);
            if (lot == null) return null;

            // 2. 查询停车场包含的所有区域
            List<ParkingZone> zones = parkingLotDao.findZonesByLotId(lotId);
            lot.setZones(zones);

            int totalSpaces = 0;
            int availableSpaces = 0;

            // 3. 遍历区域，计算每个区域的车位统计，并汇总到停车场
            for (ParkingZone zone : zones) {
                // 3.1 查询区域的所有车位
                List<ParkingSpace> spaces = parkingZoneDao.findSpacesByZoneId(zone.getId());
                zone.setSpaces(spaces);
                
                // 3.2 计算区域总车位数和可用车位数
                int zoneTotal = parkingSpaceDao.countTotalByZoneId(zone.getId());
                int zoneAvailable = parkingSpaceDao.countAvailableByZoneId(zone.getId());

                // 3.3 设置区域统计数据
                zone.setTotalSpaces(zoneTotal);
                zone.setAvailableSpaces(zoneAvailable);

                // 3.4 汇总到停车场
                totalSpaces += zoneTotal;
                availableSpaces += zoneAvailable;
            }

            // 4. 设置停车场总车位和可用车位
            lot.setTotalSpaces(totalSpaces);
            lot.setAvailableSpaces(availableSpaces);
            parkingLotDao.updateSpaces(lot);
            return lot;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ParkingLot> findAll() {
        try {
            List<ParkingLot> lots = parkingLotDao.findAll();
            // 为每个停车场计算总车位数和可用车位数
            for (ParkingLot lot : lots) {
                List<ParkingZone> zones = parkingLotDao.findZonesByLotId(lot.getId());

                int totalSpaces = 0;
                int availableSpaces = 0;
                
                for (ParkingZone zone : zones) {
                    int zoneTotal = parkingSpaceDao.countTotalByZoneId(zone.getId());
                    int zoneAvailable = parkingSpaceDao.countAvailableByZoneId(zone.getId());
                    totalSpaces += zoneTotal;
                    availableSpaces += zoneAvailable;
                }

                lot.setTotalSpaces(totalSpaces);
                lot.setAvailableSpaces(availableSpaces);
                parkingLotDao.updateSpaces(lot);
            }
            return lots;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Result add(ParkingLot parkingLot) {
        Result result = new Result();
        try {
            int rows=parkingLotDao.add(parkingLot);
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
    public Result update(int id, String name, String address) {
        Result result = new Result();
        try {
            int rows=parkingLotDao.update(id,name,address);
            if (rows==1){
                result.setCode(200).setMsg("修改成功");
            }else {
                result.setCode(500).setMsg("修改失败");
            }
        }catch (SQLException e) {
            result.setCode(500).setMsg("修改失败");
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public Result del(int id) {
        Result result = new Result();
        try {
            List<ParkingZone> zones = parkingZoneDao.findByLotId(id);
            if (!zones.isEmpty()){
                result.setCode(500).setMsg("该停车场下有区域，不能删除");
            }else {
                int rows=parkingLotDao.del(id);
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
