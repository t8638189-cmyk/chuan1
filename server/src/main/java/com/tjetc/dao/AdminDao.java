package com.tjetc.dao;

import com.tjetc.domain.Admin;

import java.sql.SQLException;
import java.util.List;

public interface AdminDao {
    Admin findByUsername(String username) throws SQLException;

    List<Admin> findAll() throws SQLException;

    int add(String username, String password) throws SQLException;

    int update(Admin admin) throws SQLException;

    Admin finById(int id) throws SQLException;

    int del(int id) throws SQLException;
}
