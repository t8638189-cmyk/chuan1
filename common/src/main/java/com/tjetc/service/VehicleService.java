package com.tjetc.service;

import com.tjetc.domain.Vehicle;
import com.tjetc.vo.Result;

public interface VehicleService {
    Result addVehicle(Vehicle vehicle);

    Vehicle findByPlate(String licensePlate);
}
