package com.tjetc.service;

import com.tjetc.domain.Admin;
import com.tjetc.domain.User;
import com.tjetc.domain.Vehicle;
import com.tjetc.vo.Result;

import java.util.List;

public interface UserService {
    Result login(String username, String password);

    User findByUsername(String username);

    Result register(User user);

    List<User> findAll();

    Result update(User user);

    Result del(int id);

    User findById(int userId);

}
