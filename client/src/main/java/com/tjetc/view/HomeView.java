package com.tjetc.view;

import com.tjetc.Util.Util;
import com.tjetc.view.admin.AdminLoginView;
import com.tjetc.view.user.UserLoginView;
import com.tjetc.view.user.UserRegisterView;

import java.util.Scanner;

public class HomeView {
    private Scanner sc= Util.scanner;
    public void start(){
     while (true){
         System.out.println("========停车场管理系统=======");
         System.out.println("1.管理员登录");
         System.out.println("2.用户登录");
         System.out.println("3.用户注册");
         System.out.println("0.退出系统");
         System.out.println("请输入功能编号(0-3):");
         int i = sc.nextInt();
         switch (i){
             case 1:
                 new AdminLoginView().login();
                 break;
             case 2:
                 new UserLoginView().login();
                 break;
             case 3:
                 new UserRegisterView().register();
                 break;
             case 0:
                 System.out.println("退出成功");
                 System.exit(0);
                 break;
             default:
                 System.out.println("输入有误!");
                 break;
         }
     }
    }
}
