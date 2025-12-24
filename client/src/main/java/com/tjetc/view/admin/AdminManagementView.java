package com.tjetc.view.admin;

import com.tjetc.Util.Util;
import com.tjetc.domain.Admin;
import com.tjetc.proxy.ClientProxy;
import com.tjetc.service.AdminService;
import com.tjetc.vo.Result;

import java.util.List;
import java.util.Scanner;

public class AdminManagementView {
    private final Scanner sc = Util.scanner;
    private final AdminService adminService=(AdminService) ClientProxy.getProxy(AdminService.class);
    public void start() {
        while (true){
            System.out.println("=========== 管理员管理 ===========");
            System.out.println("1:管理员列表");
            System.out.println("2:添加管理员");
            System.out.println("3:修改管理员");
            System.out.println("4:删除管理员");
            System.out.println("0:返回上一级");
            System.out.println("请输入功能编号(0-4):");
            int i = sc.nextInt();
            switch (i){
                case 1:
                    findAll();
                    break;
                case 2:
                    add();
                    break;
                case 3:
                    update();
                    break;
                case 4:
                    del();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("输入有误!");
                    break;
            }
        }
    }

    private void del() {
        findAll();
        System.out.println("请输入要删除的管理员id:");
        int id = sc.nextInt();
        Admin admin=adminService.findNyId(id);
        if (admin.getId()==Util.loginAdmin.getId()){
            System.out.println("无法删除当前登录账号");
        }else {
            Result result=adminService.del(id);
            System.out.println(result.getMsg());
        }
    }

    private void update() {
        findAll();
        String newName;
        System.out.println("请输入要修改的管理员编号");
        int id = sc.nextInt();
        while (true){
            System.out.println("请输入修改后的用户名:");
            newName = sc.next();
            Admin admin=adminService.findByUsername(newName);
            if (admin!=null&&admin.getId()!=id){
                System.out.println("该用户名已存在,请重新输入");
            }else {
                break;
            }
        }
        System.out.println("请输入新密码:");
        String password = sc.next();
        Admin admin = new Admin(id, newName, password);
        Result result=adminService.update(admin);
        System.out.println(result.getMsg());
    }

    private void add() {
        String username;
        while (true){
            System.out.println("请输入用户名:");
            username = sc.next();
            Admin admin=adminService.findByUsername(username);
            if (admin!=null){
                System.out.println("该用户名已存在");
            }else {
                break;
            }
        }
        System.out.println("请输入密码:");
        String password = sc.next();
        Result result=adminService.add(username,password);
        System.out.println(result.getMsg());
    }

    private void findAll() {
        List<Admin> list=adminService.findAll();
        if (list!=null&&!list.isEmpty()){
            System.out.println("=====管理员列表=====");
            for (Admin admin : list) {
                System.out.println("管理员id:"+admin.getId()+",管理员姓名:"+admin.getUsername());
            }
        }else {
            System.out.println("暂无数据");
        }
    }
}
