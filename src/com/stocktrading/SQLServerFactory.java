package com.stocktrading;
 
import java.sql.Connection;
import java.sql.DriverManager;
 
public class SQLServerFactory extends DatabaseFactory {
 
    private static final String URL = "jdbc:sqlserver://localhost:14001;" +
            "databaseName=StockTrading;" +
            "encrypt=true;" +
            "trustServerCertificate=true";
    private static final String USER = "sa";
    private static final String PASSWORD = "PH@123456789";
 
    @Override
    public Connection createConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
 