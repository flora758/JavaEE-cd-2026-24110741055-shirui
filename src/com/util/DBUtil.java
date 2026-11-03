package com.util;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

/**
 * JDBC 工具类：加载 db.properties、获取连接、释放资源
 */
public final class DBUtil {

    private static final Properties PROPS = new Properties();

    static {
        InputStream in = null;
        try {
            in = DBUtil.class.getClassLoader().getResourceAsStream("db.properties");
            if (in != null) {
                PROPS.load(in);
            }
            Class.forName(PROPS.getProperty("jdbc.driver", "com.mysql.jdbc.Driver"));
        } catch (Exception e) {
            throw new ExceptionInInitializerError("加载数据库配置失败：" + e.getMessage());
        } finally {
            if (in != null) {
                try {
                    in.close();
                } catch (Exception ignore) {
                }
            }
        }
    }

    private DBUtil() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                PROPS.getProperty("jdbc.url"),
                PROPS.getProperty("jdbc.username"),
                PROPS.getProperty("jdbc.password"));
    }

    public static void close(ResultSet rs, Statement st, Connection conn) {
        if (rs != null) {
            try {
                rs.close();
            } catch (SQLException ignore) {
            }
        }
        if (st != null) {
            try {
                st.close();
            } catch (SQLException ignore) {
            }
        }
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException ignore) {
            }
        }
    }
}
