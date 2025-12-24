package com.tjetc.dao.impl;

import com.tjetc.dao.AdminDao;
import com.tjetc.domain.Admin;
import com.tjetc.utils.Db;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.SQLException;
import java.util.List;

public class AdminDaoImpl implements AdminDao {
    @Override
    public Admin findByUsername(String username) throws SQLException {
        return Db.runner.query("select * from admin where username=?",new BeanHandler<>(Admin.class,Db.processor),username);
    }

    @Override
    public List<Admin> findAll() throws SQLException {
        return Db.runner.query("select * from admin",new BeanListHandler<>(Admin.class,Db.processor));
    }

    @Override
    public int add(String username, String password) throws SQLException {
        return Db.runner.update("insert into admin (username,password) values (?,?)",username,password);
    }

    @Override
    public int update(Admin admin) throws SQLException {
        return Db.runner.update("update admin set username=?,password=? where id=?",admin.getUsername(),admin.getPassword(),admin.getId());
    }

    @Override
    public Admin finById(int id) throws SQLException {
        return Db.runner.query("select * from admin where id=?",new BeanHandler<>(Admin.class,Db.processor),id);
    }

    @Override
    public int del(int id) throws SQLException {
        return Db.runner.update("delete from admin where id=?",id);
    }
}
