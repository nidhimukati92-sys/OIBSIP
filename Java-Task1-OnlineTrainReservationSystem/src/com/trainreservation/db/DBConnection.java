package com.trainreservation.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/train_reservation_db";

    private static final String USERNAME =
            System.getenv().getOrDefault("DB_USERNAME", "root");

    private static final String PASSWORD =
            System.getenv("DB_PASSWORD");

    private static Connection connection = null;

    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {

                Class.forName("com.mysql.cj.jdbc.Driver");

                if (PASSWORD == null || PASSWORD.isEmpty()) {
                    throw new SQLException(
                        "DB_PASSWORD environment variable is not set."
                    );
                }

                connection = DriverManager.getConnection(
                        URL, USERNAME, PASSWORD
                );

                System.out.println("[DB] Connected to train_reservation_db.");

            }
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("[DB] Database connection failed.");
            e.printStackTrace();
        }

        return connection;
    }

    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                connection = null;
                System.out.println("[DB] Connection closed.");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}