package com.orgsurat.db;

import java.sql.Connection;
import java.sql.DriverManager;

public class Database {
    private static final String URL  = "jdbc:mysql://localhost:3306/org_surat?useSSL=false&serverTimezone=Asia/Jakarta";
    private static final String USER = "root";
    private static final String PASS = "";

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
