package com.tjetc.proxy;

import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.Socket;
import java.util.Properties;

public class ClientProxy {
    public static Object getProxy(Class clz){
        return Proxy.newProxyInstance(clz.getClassLoader(), new Class[]{clz}, new InvocationHandler() {
            @Override
            public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                InputStream in = ClientProxy.class.getClassLoader().getResourceAsStream("client.properties");
                Properties properties = new Properties();//创建Properties对象,用于加载属性文件,并将属性文件中的属性加载到Properties对象中
                properties.load(in);//加载输入流,将属性文件中的属性加载到Properties对象中
                String serverIp = properties.getProperty("serverIP");//获取ServerIp属性值
                String serverPort = properties.getProperty("serverPort");//获取ServerPort属性值
                Socket socket = new Socket(serverIp, Integer.parseInt(serverPort));//创建Socket对象,并连接到服务器
                //输出流
                ObjectOutputStream outputStream = new ObjectOutputStream(socket.getOutputStream());
                //输入流
                ObjectInputStream inputStream = new ObjectInputStream(socket.getInputStream());
                //输出接口名
                outputStream.writeUTF(clz.getSimpleName());
                //输出方法名
                outputStream.writeUTF(method.getName());
                //输出方法参数类型数组
                outputStream.writeObject(method.getParameterTypes());
                //输出方法的参数数组
                outputStream.writeObject(args);
                //刷新流
                outputStream.flush();
                //读取服务端数据
                Object result = inputStream.readObject();
                //把结果返回给调用者
                return result;
            }
        });
    }
}



























