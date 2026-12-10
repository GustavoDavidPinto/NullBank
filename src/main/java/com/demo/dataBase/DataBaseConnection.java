package com.demo.dataBase;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DataBaseConnection {
    private static Connection conn = null;

    public static Connection getConnection() {
        if (conn == null) {
            try {
                Properties props = loadProperties();
                String url = props.getProperty("url");
                conn = DriverManager.getConnection(url, props);
            } catch (SQLException e) {
                throw new DataBaseException("Connection Error" + e.getMessage());

            }
            return conn;
        }

        return conn;
    }

    private static Properties loadProperties() {
        try (FileInputStream file = new FileInputStream("jdbc.properties")) {
            Properties props = new Properties();
            props.load(file);
            return props;
        } catch (IOException e) {
            throw new DataBaseException("Load File Error" + e.getMessage());
        }
    }

    public static void closeConnection() {

        if (conn != null) {
            try {
                conn.close();
                conn = null;
            } catch (SQLException e) {
                throw new DataBaseException("Error closing connection" + e.getMessage());
            }

        }
    }

}
