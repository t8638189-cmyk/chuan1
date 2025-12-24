package com.tjetc.service.impl;

import com.tjetc.dao.ChargingRuleDao;
import com.tjetc.dao.ParkingRecordDao;
import com.tjetc.dao.impl.ChargingRuleDaoImpl;
import com.tjetc.dao.impl.ParkingRecordDaoImpl;
import com.tjetc.domain.ChargingRule;
import com.tjetc.domain.ParkingRecord;
import com.tjetc.service.ChargingRuleService;
import com.tjetc.vo.Result;

import java.sql.SQLException;
import java.util.List;

public class ChargingRuleServiceImpl implements ChargingRuleService {
    private final ChargingRuleDao chargingRuleDao=new ChargingRuleDaoImpl();
    private final ParkingRecordDao parkingRecordDao=new ParkingRecordDaoImpl();
    @Override
    public List<ChargingRule> findAll() {
        try {
            return chargingRuleDao.findAll();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Result add(ChargingRule chargingRule) {
        Result result = new Result();
        try {
            String vehicleType = chargingRule.getVehicleType();
            ChargingRule cr=chargingRuleDao.findByType(vehicleType);
            if (cr==null){
                int rows=chargingRuleDao.add(chargingRule);
                if (rows == 1) {
                    result.setCode(200).setMsg("添加成功");
                } else {
                    result.setCode(500).setMsg("添加失败");
                }
            }else {
                result.setCode(500).setMsg("该类型已存在");
            }
        } catch (SQLException e) {
            result.setCode(500).setMsg("添加失败");
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public Result update(ChargingRule chargingRule) {
        Result result = new Result();
        try {
            ChargingRule byType = chargingRuleDao.findByType(chargingRule.getVehicleType());
            if(byType==null){
                int rows=chargingRuleDao.update(chargingRule);
                if (rows == 1) {
                    result.setCode(200).setMsg("修改成功");
                } else {
                    result.setCode(500).setMsg("修改失败");
                }
            }else {
                result.setCode(500).setMsg("修改失败，该类型已存在");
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
            ChargingRule chargingRule=chargingRuleDao.findById(id);
            boolean is=false;
            for (ParkingRecord record : parkingRecordDao.findAll()) {
                if (record.getVehicleType().equals(chargingRule.getVehicleType())){
                    is=true;
                }
            }
            if (is){
                result.setCode(500).setMsg("该收费规则正在使用，无法删除");
            }else {
                int rows=chargingRuleDao.del(id);
                if (rows == 1) {
                    result.setCode(200).setMsg("删除成功");
                } else {
                    result.setCode(500).setMsg("删除失败");
                }
            }
        } catch (SQLException e) {
            result.setCode(500).setMsg("删除失败");
            throw new RuntimeException(e);
        }


        return result;
    }

    @Override
    public ChargingRule findByType(String vehicleType) {
        try {
            return chargingRuleDao.findByType(vehicleType);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
