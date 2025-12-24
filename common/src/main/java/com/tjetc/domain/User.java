package com.tjetc.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class User implements Serializable {
    private Integer id;//用户id
    private String username;//用户名
    private String password;//密码
    private String name;//真实姓名
    private String email;//邮箱
    private String phone;//手机号
    private String addr;//地址
    public User(String username, String password, String name, String email, String phone, String addr) {
        this.username = username;
        this.password = password;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.addr = addr;
    }
}
