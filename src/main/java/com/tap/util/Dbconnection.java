package com.tap.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Dbconnection {

    private static final String DEFAULT_URL =
            "jdbc:mysql://localhost:3306/food_delivery_application";
    private static final String DEFAULT_USER = "root";

    private static final Properties FILE_PROPS = loadProperties();

    private static Properties loadProperties() {
        Properties props = new Properties();
        try (InputStream in = Dbconnection.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (in != null) {
                props.load(in);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return props;
    }

    private static String resolveSetting(String envKey, String propKey, String fallback) {
        String envVal = System.getenv(envKey);
        if (envVal != null && !envVal.isEmpty()) {
            return envVal;
        }
        String propVal = FILE_PROPS.getProperty(propKey);
        if (propVal != null && !propVal.isEmpty()) {
            return propVal;
        }
        return fallback;
    }

    public static Connection getConnection() {
        String url = resolveSetting("FOODLOGIN_DB_URL", "db.url", DEFAULT_URL);
        String username = resolveSetting("FOODLOGIN_DB_USER", "db.username", DEFAULT_USER);
        String password = resolveSetting("FOODLOGIN_DB_PASSWORD", "db.password", "");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(url, username, password);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}
