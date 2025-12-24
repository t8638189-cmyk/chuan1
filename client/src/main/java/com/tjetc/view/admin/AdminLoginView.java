package com.tjetc.view.admin;

import com.tjetc.Util.Util;
import com.tjetc.domain.Admin;
import com.tjetc.proxy.ClientProxy;
import com.tjetc.service.AdminService;
import com.tjetc.vo.Result;

import java.util.Scanner;

public class AdminLoginView {
    private final Scanner sc=Util.scanner;
    private final AdminService adminService=(AdminService) ClientProxy.getProxy(AdminService.class);
    public void login() {
        System.out.println("管理员登录");
        System.out.println("请输入用户名:");
        String username = sc.next();
        System.out.println("请输入密码:");
        String password = sc.next();
        Result result=adminService.login(username,password);
        System.out.println(result.getMsg());
        if (result.getCode()==200){
            Util.loginAdmin= (Admin) result.getData();
            new AdminHomeView().start();
        }
    }
}
