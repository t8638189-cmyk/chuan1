package com.tjetc.utils;

import com.alibaba.druid.pool.DruidDataSourceFactory;
import org.apache.commons.dbutils.BasicRowProcessor;
import org.apache.commons.dbutils.BeanProcessor;
import org.apache.commons.dbutils.GenerousBeanProcessor;
import org.apache.commons.dbutils.QueryRunner;

import javax.sql.DataSource;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

public class Db {
    private static DataSource dataSource;
    static {
        InputStream inputStream = Db.class.getClassLoader().getResourceAsStream("db.properties");
        Properties properties = new Properties();
        try {
            properties.load(inputStream);
            dataSource= DruidDataSourceFactory.createDataSource(properties);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public static BasicRowProcessor processor=new BasicRowProcessor(new GenerousBeanProcessor());
    public static QueryRunner runner=new QueryRunner(dataSource);
    private static ThreadLocal<Connection> local=new ThreadLocal<>();
    public static   Connection getConnection(){
        Connection connection = local.get();
        if (connection==null){
            try {
                connection=dataSource.getConnection();
                local.set(connection);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        return connection;
    }
    public static void start(){
        try {
            getConnection().setAutoCommit(false);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public static void commit(){
        try {
            getConnection().commit();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public static void rollback(){
        try {
            getConnection().rollback();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public static void close(){
        try {
            getConnection().close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            local.remove();
        }
    }

}
