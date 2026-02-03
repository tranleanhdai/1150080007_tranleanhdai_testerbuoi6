package com.lab6.ou;

import java.sql.Connection;
import java.sql.DriverManager;

public class TestJdbc {
    public static void main(String[] args) throws Exception {

        String url =
            "jdbc:sqlserver://DESKTOP-NG5TJ8L;" +
            "instanceName=MSSQLSERVER01;" +
            "databaseName=lab6;" +
            "encrypt=true;" +
            "trustServerCertificate=true;" +
            "integratedSecurity=true;";

        try (Connection c = DriverManager.getConnection(url)) {
            System.out.println("CONNECTED OK: " +
                    c.getMetaData().getDatabaseProductName());
        }
    }
}
