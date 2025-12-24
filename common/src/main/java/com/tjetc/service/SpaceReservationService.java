package com.tjetc.service;

import com.tjetc.domain.SpaceReservation;
import com.tjetc.vo.Result;

import java.util.List;

public interface SpaceReservationService {
    List<SpaceReservation> findAll();

    Result add(SpaceReservation spaceReservation);

    SpaceReservation findById(int id);

    Result updateStatus(int id, String oldStatus, String newStatus);

    Result del(int id);
}
