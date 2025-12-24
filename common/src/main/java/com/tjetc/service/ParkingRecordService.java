package com.tjetc.service;

import com.tjetc.domain.ParkingRecord;
import com.tjetc.vo.Result;

import java.util.List;

public interface ParkingRecordService {
    Result add(ParkingRecord record);

    List<ParkingRecord> findUnpaidRecords(Integer userId);

    List<ParkingRecord> pageList(int curPage, int pageSize);

    List<ParkingRecord> findAll();

    ParkingRecord findById(int id);

    Result del(int id);

    Result checkout(int recordId, int userid, int couponId);

    List<ParkingRecord> findByUid(Integer id);
}
