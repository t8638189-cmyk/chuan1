package com.tjetc.view.user;

import com.tjetc.Util.Util;
import com.tjetc.domain.User;
import com.tjetc.proxy.ClientProxy;
import com.tjetc.service.UserService;
import com.tjetc.vo.Result;

import java.util.Scanner;

public class UserLoginView {
    private final Scanner sc=Util.scanner;
    private final UserService userService=(UserService) ClientProxy.getProxy(UserService.class);
    public void login() {
        System.out.println("用户登录");
        System.out.println("请输入用户名:");
        String username = sc.next();
        System.out.println("请输入密码:");
        String password = sc.next();
        Result result=userService.login(username,password);
        System.out.println(result.getMsg());
        if (result.getCode()==200){
            Util.loginUser=(User) result.getData();
            new UserHomeView().start();
        }
    }
}
