package com.stocktrading;

public class Trade {
    private int id;
    private String stockSymbol;
    private int quantity;
    private double price;
    private String action;
    private String tradeDate;

    public Trade(int id, String stockSymbol, int quantity, double price, String action, String tradeDate) {
        this.id = id;
        this.stockSymbol = stockSymbol;
        this.quantity = quantity;
        this.price = price;
        this.action = action;
        this.tradeDate = tradeDate;
    }

    public int getId() { return id; }
    public String getStockSymbol() { return stockSymbol; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }
    public String getAction() { return action; }
    public String getTradeDate() { return tradeDate; }
}