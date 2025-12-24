package com.tjetc.service.impl;

import com.tjetc.dao.VehicleDao;
import com.tjetc.dao.impl.VehicleDaoImpl;
import com.tjetc.domain.Vehicle;
import com.tjetc.service.VehicleService;
import com.tjetc.vo.Result;

import java.sql.SQLException;

public class VehicleServiceImpl implements VehicleService {
    private final VehicleDao vehicleDao=new VehicleDaoImpl();
    @Override
    public Result addVehicle(Vehicle vehicle) {
        Result result = new Result();
        try {
            Vehicle vehicle1 = vehicleDao.findByPlate(vehicle.getLicensePlate());
            if (vehicle1!=null){
                result.setCode(400).setMsg("车牌号已存在");
            }else {
                int i = vehicleDao.add(vehicle);
                if (i>0){
                    result.setCode(200).setMsg("添加成功");
                }else {
                    result.setCode(400).setMsg("添加失败");
                }
            }
        } catch (SQLException e) {
            result.setCode(400).setMsg("添加失败");
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public Vehicle findByPlate(String licensePlate) {
        Vehicle vehicle;
        try {
            vehicle = vehicleDao.findByPlate(licensePlate);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return vehicle;
    }
}
