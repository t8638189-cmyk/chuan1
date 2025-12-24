package com.tjetc.service.impl;

import com.tjetc.dao.AdminDao;
import com.tjetc.dao.impl.AdminDaoImpl;
import com.tjetc.domain.Admin;
import com.tjetc.service.AdminService;
import com.tjetc.vo.Result;

import java.sql.SQLException;
import java.util.List;

public class AdminServiceImpl implements AdminService {
    private AdminDao adminDao=new AdminDaoImpl();
    @Override
    public Result login(String username, String password) {
        Result result = new Result();
        try {
            Admin admin =adminDao.findByUsername(username);
            if (null == admin) {
                result.setCode(100).setMsg("用户名不存在");
            } else {
                if (!admin.getPassword().equals(password)) {
                    result.setCode(501).setMsg("密码不正确");
                } else {
                    result.setCode(200).setMsg("登录成功").setData(admin);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public List<Admin> findAll() {
        try {
            return adminDao.findAll();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Admin findByUsername(String username) {
        try {
            return adminDao.findByUsername(username);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Result add(String username, String password) {
        Result result = new Result();
        try {
            int rows=adminDao.add(username,password);
            if (rows==1){
                result.setCode(200).setMsg("添加成功");
            }else {
                result.setCode(500).setMsg("添加失败");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public Result update(Admin admin) {
        Result result = new Result();
        try {
            Admin ad = adminDao.findByUsername(admin.getUsername());
            if (ad!=null&&ad.getId().equals(admin.getId())){
                result.setCode(200).setMsg("修改成功");
            }
            int rows=adminDao.update(admin);
            if (rows==1){
                result.setCode(200).setMsg("修改成功");
            }else {
                result.setCode(500).setMsg("修改失败");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public Result del(int id) {
        Result result = new Result();
        try {
            Admin admin=adminDao.finById(id);
            if (admin==null){
                result.setCode(500).setMsg("管理员不存在，无法删除");
            }else {
                int rows=adminDao.del(id);
                if (rows==1){
                    result.setCode(200).setMsg("删除成功");
                }else {
                    result.setCode(500).setMsg("删除失败");
                }
            }
        } catch (SQLException e) {
            result.setCode(500).setMsg("删除失败");
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public Admin findNyId(int id) {
        try {
            return adminDao.finById(id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
