package com.parking.util;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Properties;

public class DBUtil {
    // 定义一个静态的Properties属性集对象，存储数据库配置信息
    private static Properties props = new Properties();
    // 静态代码块，类加载时执行且仅执行一次
    static {
//        通过类加载器，读取项目中 src 目录下的 db.properties 配置文件，把文件内容加载成字节输入流，供后续读取里面的数据库连接配置（url / 账号 / 密码 / 驱动）
        try (InputStream in = DBUtil.class.getClassLoader().getResourceAsStream("db.properties")) {
            // 判断配置文件输入流是否为空
            if (in == null) {
                throw new RuntimeException("Cannot find db.properties in classpath");
            }
            // 加载配置文件内容到props对象
            props.load(in);
            // 加载数据库驱动类
            Class.forName(props.getProperty("db.driver"));
        } catch (Exception e) {
            // 捕获所有异常并打印异常信息
            e.printStackTrace();
        }
    }
    // 获取数据库连接的静态方法
    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                    props.getProperty("db.url"),
                    props.getProperty("db.username"),
                    props.getProperty("db.password")
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    // 关闭数据库资源的静态方法
    public static void close(Connection conn, Statement stmt, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            if (conn != null) conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}