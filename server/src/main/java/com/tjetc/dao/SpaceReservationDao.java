package com.tjetc.dao;

import com.tjetc.domain.SpaceReservation;

import java.sql.SQLException;
import java.util.List;

public interface SpaceReservationDao {
    SpaceReservation findById(int id) throws SQLException;

    SpaceReservation findByUid(int id) throws SQLException;

    SpaceReservation findBySid(int id) throws SQLException;

    List<SpaceReservation> findAll() throws SQLException;

    int add(SpaceReservation spaceReservation) throws SQLException;

    int updateStatus(int id, String oldStatus, String newStatus) throws SQLException;

    int del(int id) throws SQLException;
}
