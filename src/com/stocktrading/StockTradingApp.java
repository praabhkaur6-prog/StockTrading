package com.stocktrading;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class StockTradingApp extends JFrame {

    private JTextField symbolField, quantityField, priceField;
    private JComboBox<String> actionBox;
    private DefaultTableModel tableModel;
    private JTable table;
    private TradeDAO tradeDAO = new TradeDAO();

    public StockTradingApp() {
        setTitle("Stock Trading App");
        setSize(900, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Color bgDark = new Color(13, 17, 23);
        Color bgPanel = new Color(22, 27, 34);
        Color bgField = new Color(33, 38, 45);
        Color green = new Color(0, 255, 135);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(bgDark);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Title
        JLabel title = new JLabel("Stock Trading Platform", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(green);
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        mainPanel.add(title, BorderLayout.NORTH);

        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(bgPanel);
        formPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Row 1 - Labels
        gbc.gridy = 0;
        gbc.gridx = 0; formPanel.add(createLabel("Stock Symbol"), gbc);
        gbc.gridx = 1; formPanel.add(createLabel("Quantity"), gbc);
        gbc.gridx = 2; formPanel.add(createLabel("Price ($)"), gbc);
        gbc.gridx = 3; formPanel.add(createLabel("Action"), gbc);

        // Row 2 - Fields
        symbolField = createField(bgField);
        quantityField = createField(bgField);
        priceField = createField(bgField);
        actionBox = new JComboBox<>(new String[]{"BUY", "SELL"});
        actionBox.setBackground(bgField);
        actionBox.setForeground(Color.WHITE);
        actionBox.setFont(new Font("Arial", Font.PLAIN, 14));

        gbc.gridy = 1;
        gbc.gridx = 0; gbc.weightx = 1; formPanel.add(symbolField, gbc);
        gbc.gridx = 1; formPanel.add(quantityField, gbc);
        gbc.gridx = 2; formPanel.add(priceField, gbc);
        gbc.gridx = 3; formPanel.add(actionBox, gbc);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setBackground(bgDark);

        JButton addButton = createButton("Add Trade", green, Color.BLACK);
        JButton refreshButton = createButton("Refresh", new Color(33, 150, 243), Color.WHITE);
        JButton deleteButton = createButton("Delete Selected", new Color(255, 59, 59), Color.WHITE);

        addButton.addActionListener(e -> addTrade());
        refreshButton.addActionListener(e -> loadTrades());
        deleteButton.addActionListener(e -> deleteTrade());

        buttonPanel.add(addButton);
        buttonPanel.add(refreshButton);
        buttonPanel.add(deleteButton);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(bgDark);
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Table
        String[] columns = {"ID", "Symbol", "Quantity", "Price", "Action", "Date"};
        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };
        table = new JTable(tableModel);
        table.setBackground(bgPanel);
        table.setForeground(Color.WHITE);
        table.setGridColor(new Color(48, 54, 61));
        table.getTableHeader().setBackground(bgDark);
        table.getTableHeader().setForeground(green);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.setRowHeight(32);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setSelectionBackground(new Color(48, 54, 61));
        table.setSelectionForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(bgPanel);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(48, 54, 61)));

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel);
        loadTrades();
    }

    private JTextField createField(Color bg) {
        JTextField field = new JTextField();
        field.setBackground(bg);
        field.setForeground(Color.WHITE);
        field.setCaretColor(Color.WHITE);
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(48, 54, 61)),
            BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
        field.setPreferredSize(new Dimension(180, 38));
        return field;
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(new Color(180, 180, 180));
        label.setFont(new Font("Arial", Font.PLAIN, 13));
        return label;
    }

    private JButton createButton(String text, Color bg, Color fg) {
        JButton button = new JButton(text);
        button.setBackground(bg);
        button.setForeground(fg);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    private void addTrade() {
        try {
            String symbol = symbolField.getText().trim().toUpperCase();
            String quantityText = quantityField.getText().trim();
            String priceText = priceField.getText().trim();

            if (symbol.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a stock symbol!");
                return;
            }
            if (quantityText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a quantity!");
                return;
            }
            if (priceText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a price!");
                return;
            }

            int quantity = Integer.parseInt(quantityText);
            double price = Double.parseDouble(priceText);
            String action = (String) actionBox.getSelectedItem();

            tradeDAO.addTrade(symbol, quantity, price, action);
            loadTrades();
            symbolField.setText("");
            quantityField.setText("");
            priceField.setText("");
            JOptionPane.showMessageDialog(this, "Trade added successfully!");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Quantity and Price must be numbers!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void loadTrades() {
        try {
            tableModel.setRowCount(0);
            List<Trade> trades = tradeDAO.getAllTrades();
            for (Trade t : trades) {
                tableModel.addRow(new Object[]{
                    t.getId(),
                    t.getStockSymbol(),
                    t.getQuantity(),
                    "$" + String.format("%.2f", t.getPrice()),
                    t.getAction(),
                    t.getTradeDate()
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading trades: " + ex.getMessage());
        }
    }

    private void deleteTrade() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a row to delete!");
            return;
        }
        int id = (int) tableModel.getValueAt(selectedRow, 0);
        try {
            tradeDAO.deleteTrade(id);
            loadTrades();
            JOptionPane.showMessageDialog(this, "Trade deleted!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error deleting trade: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StockTradingApp().setVisible(true));
    }
}
