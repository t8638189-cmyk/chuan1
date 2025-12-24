package com.tjetc.dao;

import com.tjetc.domain.User;

import java.sql.SQLException;
import java.util.List;

public interface UserDao {
    User findByUsername(String username) throws SQLException;

    int add(User user) throws SQLException;

    List<User> findAll() throws SQLException;

    int update(User user) throws SQLException;

    int del(int id) throws SQLException;

    User findById(int userId) throws SQLException;
}
