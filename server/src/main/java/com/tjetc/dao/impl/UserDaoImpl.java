package com.tjetc.dao.impl;

import com.tjetc.dao.UserDao;
import com.tjetc.domain.User;
import com.tjetc.utils.Db;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.SQLException;
import java.util.List;

public class UserDaoImpl implements UserDao {
    @Override
    public User findById(int userId) throws SQLException {
        return Db.runner.query("select * from user where id=?",new BeanHandler<>(User.class,Db.processor),userId);
    }

    @Override
    public User findByUsername(String username) throws SQLException {
        return Db.runner.query("select * from user where username=?",new BeanHandler<>(User.class,Db.processor),username);
    }

    @Override
    public int add(User user) throws SQLException {
        return Db.runner.update("insert into user (username,password,name,email,phone,addr) values (?,?,?,?,?,?)",
                user.getUsername(),user.getPassword(),user.getName(),user.getEmail(),user.getPhone(),user.getAddr());
    }

    @Override
    public List<User> findAll() throws SQLException {
        return Db.runner.query("select * from user",new BeanListHandler<>(User.class,Db.processor));
    }

    @Override
    public int update(User user) throws SQLException {
        return Db.runner.update("update user set username=?,password=?,name=?,email=?,phone=?,addr=? where id=?",
                user.getUsername(),user.getPassword(),user.getName(),user.getEmail(),user.getPhone(),user.getAddr(),user.getId());
    }

    @Override
    public int del(int id) throws SQLException {
        return Db.runner.update("delete from user where id=?",id);
    }
}
