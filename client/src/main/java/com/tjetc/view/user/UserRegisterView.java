package com.tjetc.view.user;

import com.tjetc.Util.Util;
import com.tjetc.domain.User;
import com.tjetc.proxy.ClientProxy;
import com.tjetc.service.UserService;
import com.tjetc.vo.Result;

import java.util.Scanner;

public class UserRegisterView {
    private final Scanner sc= Util.scanner;
    private final UserService userService=(UserService) ClientProxy.getProxy(UserService.class);
    public void register() {
        String username;
        System.out.println("用户注册");
        while (true){
            System.out.println("请输入用户名称:");
            username = sc.next();
            User user=userService.findByUsername(username);
            if (user!=null){
                System.out.println("该用户已存在,请重新输入!");
            }else {
                break;
            }
        }
        System.out.println("请输入密码:");
        String password = sc.next();
        System.out.println("请输入真实姓名:");
        String name = sc.next();
        System.out.println("请输入邮箱:");
        String email = sc.next();
        String phone;
        while (true){
            System.out.println("请输入手机号:");
            phone = sc.next();
            if (!phone.matches("1[356789]\\d{9}")){
                System.out.println("手机号码格式不正确，请重新输入!");
            }else {
                break;
            }
        }
        System.out.println("请输入地址:");
        String addr = sc.next();
        User user = new User(username, password, name, email, phone, addr);
        Result result=userService.register(user);
        System.out.println(result.getMsg());
        if (result.getCode()==200){
            new UserLoginView().login();
        }
    }
}
