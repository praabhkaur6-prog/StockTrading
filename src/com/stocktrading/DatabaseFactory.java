package com.stocktrading;
 
import java.sql.Connection;
 
public abstract class DatabaseFactory {
    
    // Abstract method - every database type must implement this
    public abstract Connection createConnection() throws Exception;
    
    // Factory method - decides which database to use
    public static DatabaseFactory getFactory(String dbType) {
        switch (dbType.toLowerCase()) {
            case "sqlserver":
                return new SQLServerFactory();
            default:
                throw new IllegalArgumentException("Unknown database type: " + dbType);
        }
    }
}
