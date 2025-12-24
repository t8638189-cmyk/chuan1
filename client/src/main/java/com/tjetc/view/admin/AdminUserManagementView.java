package com.tjetc.view.admin;

import com.tjetc.Util.Util;
import com.tjetc.domain.User;
import com.tjetc.proxy.ClientProxy;
import com.tjetc.service.UserService;
import com.tjetc.view.user.UserLoginView;
import com.tjetc.vo.Result;

import java.util.List;
import java.util.Scanner;

public class AdminUserManagementView {
    private final Scanner sc= Util.scanner;
    private final UserService userService=(UserService) ClientProxy.getProxy(UserService.class);
    public void start() {
        while (true){
            System.out.println("=========== 用户管理 ===========");
            System.out.println("1:用户列表");
            System.out.println("2:添加用户");
            System.out.println("3:修改用户");
            System.out.println("4:删除用户");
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
        System.out.println("请输入要删除的用户id:");
        int id = sc.nextInt();
        Result result=userService.del(id);
        System.out.println(result.getMsg());
    }

    private void update() {
        System.out.println("请输入要修改的用户id:");
        int id = sc.nextInt();
        String username;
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
        User user = new User(id, username, password, name, email, phone, addr);
        Result result=userService.update(user);
        System.out.println(result.getMsg());
    }

    private void add() {
        String username;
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
    }

    private void findAll() {
        List<User> list=userService.findAll();
        if (list!=null&&!list.isEmpty()){
            for (User user : list) {
                System.out.println("用户id:"+user.getId()+",用户账号:"+user.getUsername()+",用户真实姓名:"+user.getName());
            }
        }else {
            System.out.println("暂无数据");
        }
    }
}
