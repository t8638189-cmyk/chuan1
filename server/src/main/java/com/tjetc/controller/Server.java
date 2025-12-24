package com.tjetc.controller;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Properties;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server {
    public static void main(String[] args) {
        try  {
            InputStream in = Server.class.getClassLoader().getResourceAsStream("server.properties");
            Properties properties = new Properties();
            properties.load(in);
            String serverPort = properties.getProperty("severPort");
            //创建ServerSocket
            ServerSocket serverSocket = new ServerSocket(Integer.parseInt(serverPort));
            System.out.println("服务器启动成功");
            //建立线程池
            ExecutorService pool = Executors.newFixedThreadPool(100);
            while (true) {
                Socket socket = serverSocket.accept();
                pool.execute(new Runnable() {
                    @Override
                    public void run() {
                        try {
                            //输入流
                            ObjectInputStream inputStream = new ObjectInputStream(socket.getInputStream());
                            //输出流
                            ObjectOutputStream outputStream = new ObjectOutputStream(socket.getOutputStream());
                            //接收接口名
                            String interfaceName = inputStream.readUTF();
                            //接受方法名
                            String methodName = inputStream.readUTF();
                            //接收方法参数类型数组
                            Class[] paramTypes = (Class[]) inputStream.readObject();
                            //接受方法实参数组
                            Object[] methodArgs = (Object[]) inputStream.readObject();
                            //根据属性文件取得接口名对应的实现类的字符串com.tjetc.service.impl.AdminServiceImpl
                            String implClassStr = properties.getProperty(interfaceName);
                            //使用反射创建实现类的类对象
                            Class<?> implClass = Class.forName(implClassStr);
                            //得到无参构造方法
                            Object implObj = implClass.getDeclaredConstructor().newInstance();
                            //使用反射得到方法
                            Method method = implClass.getDeclaredMethod(methodName, paramTypes);
                            //使用反射调用方法
                            Object result = method.invoke(implObj, methodArgs);
                            //写回前端
                            outputStream.writeObject(result);
                            outputStream.flush();
                            socket.close();

                        } catch (IOException | ClassNotFoundException | InvocationTargetException |
                                 InstantiationException | IllegalAccessException | NoSuchMethodException e) {
                            throw new RuntimeException(e);
                        }
                    }
                });
            }
        } catch (IOException e) {
        }

    }
}
