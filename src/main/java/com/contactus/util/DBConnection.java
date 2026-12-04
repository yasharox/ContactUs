
package com.contactus.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:postgresql://localhost:5432/contactus_db";

    private static final String USERNAME = "contactus_user";

    private static final String PASSWORD = "ContactDB@123";

    public static Connection getConnection() {

        Connection connection = null;

        try {

            Class.forName("org.postgresql.Driver");

            connection = DriverManager.getConnection(
                    URL,
                    USERNAME,
                    PASSWORD
            );

            System.out.println("Database connected successfully!");

        } catch (ClassNotFoundException | SQLException e) {

            System.out.println("Database connection failed!");

            e.printStackTrace();
        }

        return connection;
    }
}

