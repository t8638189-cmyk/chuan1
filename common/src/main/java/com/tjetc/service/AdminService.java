package com.tjetc.service;

import com.tjetc.domain.Admin;
import com.tjetc.vo.Result;

import java.util.List;

public interface AdminService {
    Result login(String username, String password);

    List<Admin> findAll();

    Admin findByUsername(String username);

    Result add(String username, String password);
    Result update(Admin admin);

    Result del(int id);

    Admin findNyId(int id);
}
