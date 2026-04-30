package com.bank.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        Connection con = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Database connection
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/bankdb1",
                    "root",
                    "#Aashni1705#");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}