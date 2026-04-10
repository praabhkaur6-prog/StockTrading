package com.stocktrading;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TradeDAO {

    public void addTrade(String symbol, int quantity, double price, String action) throws Exception {
        Connection conn = DBConnection.getConnection();
        String sql = "INSERT INTO trades (stock_symbol, quantity, price, action) VALUES (?, ?, ?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, symbol);
        stmt.setInt(2, quantity);
        stmt.setDouble(3, price);
        stmt.setString(4, action);
        stmt.executeUpdate();
        conn.close();
    }

    public List<Trade> getAllTrades() throws Exception {
        Connection conn = DBConnection.getConnection();
        List<Trade> trades = new ArrayList<>();
        String sql = "SELECT * FROM trades";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        while (rs.next()) {
            trades.add(new Trade(
                rs.getInt("id"),
                rs.getString("stock_symbol"),
                rs.getInt("quantity"),
                rs.getDouble("price"),
                rs.getString("action"),
                rs.getString("trade_date")
            ));
        }
        conn.close();
        return trades;
    }

    public void deleteTrade(int id) throws Exception {
        Connection conn = DBConnection.getConnection();
        String sql = "DELETE FROM trades WHERE id = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, id);
        stmt.executeUpdate();
        conn.close();
    }
}