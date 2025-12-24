package com.tjetc.vo;

import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
@Data
@Accessors(chain = true)//允许链式编程
public class Result implements Serializable {
    private Integer code;//错误码  200:正常
    private String msg;//错误消息
    private Object data;//数据
}
