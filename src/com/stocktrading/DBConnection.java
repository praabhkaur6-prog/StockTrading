package com.stocktrading;
 
import java.sql.Connection;
 
public class DBConnection {
 
    private static DatabaseFactory factory = DatabaseFactory.getFactory("sqlserver");
 
    public static Connection getConnection() throws Exception {
        return factory.createConnection();
    }
 
    // Allow switching database type if needed
    public static void setFactory(DatabaseFactory newFactory) {
        factory = newFactory;
    }
}
 