import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    private List<Stock> stocks;
    private Portfolio portfolio;

    private JFrame frame;
    private JTable marketTable;
    private DefaultTableModel marketTableModel;
    private JTable portfolioTable;
    private DefaultTableModel portfolioTableModel;
    private JLabel balanceLabel;
    private JLabel totalValueLabel;
    private JLabel profitLossLabel;

    public Main() {
        stocks = new ArrayList<>();
        // 5 Predefined stocks with Indian Rupees layout as requested
        stocks.add(new Stock("RELIANCE", "Reliance Industries", 2500.00));
        stocks.add(new Stock("TCS", "Tata Consultancy", 3400.00));
        stocks.add(new Stock("HDFCBANK", "HDFC Bank", 1600.00));
        stocks.add(new Stock("INFY", "Infosys", 1400.00));
        stocks.add(new Stock("SBIN", "State Bank of India", 600.00));

        // Initial balance ₹100,000
        portfolio = new Portfolio(100000.0);

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Fallback to default look and feel
        }

        initializeUI();
    }

    private void initializeUI() {
        frame = new JFrame("Stock Trading Platform");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000, 700);
        frame.setLayout(new BorderLayout(15, 15));
        ((JPanel) frame.getContentPane()).setBorder(new EmptyBorder(15, 15, 15, 15));

        // --- Top Panel: Summary ---
        JPanel summaryPanel = new JPanel(new GridLayout(1, 3, 20, 0));
        summaryPanel.setBorder(new TitledBorder(null, "Portfolio Summary", TitledBorder.DEFAULT_JUSTIFICATION, TitledBorder.DEFAULT_POSITION, new Font("Segoe UI", Font.BOLD, 14)));
        
        balanceLabel = createStyledLabel("Cash Balance: ₹100,000.00");
        totalValueLabel = createStyledLabel("Total Value: ₹100,000.00");
        profitLossLabel = createStyledLabel("Profit/Loss: ₹0.00");

        summaryPanel.add(balanceLabel);
        summaryPanel.add(totalValueLabel);
        summaryPanel.add(profitLossLabel);
        frame.add(summaryPanel, BorderLayout.NORTH);

        // --- Center Panel: Split Pane for Market and Portfolio ---
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
        splitPane.setResizeWeight(0.5);
        splitPane.setDividerSize(5);

        // Market Panel
        JPanel marketPanel = new JPanel(new BorderLayout(5, 5));
        marketPanel.setBorder(new TitledBorder(null, "Market View (Available Stocks)", TitledBorder.DEFAULT_JUSTIFICATION, TitledBorder.DEFAULT_POSITION, new Font("Segoe UI", Font.BOLD, 14)));
        
        String[] marketCols = {"Symbol", "Company Name", "Current Price (₹)"};
        marketTableModel = new DefaultTableModel(marketCols, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        marketTable = new JTable(marketTableModel);
        styleTable(marketTable);
        
        JScrollPane marketScroll = new JScrollPane(marketTable);
        marketPanel.add(marketScroll, BorderLayout.CENTER);

        JPanel marketControls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        JButton refreshBtn = createStyledButton("Refresh Prices");
        JButton buyBtn = createStyledButton("Buy Selected");
        marketControls.add(refreshBtn);
        marketControls.add(buyBtn);
        marketPanel.add(marketControls, BorderLayout.SOUTH);

        // Portfolio Panel
        JPanel portPanel = new JPanel(new BorderLayout(5, 5));
        portPanel.setBorder(new TitledBorder(null, "My Portfolio (Current Holdings)", TitledBorder.DEFAULT_JUSTIFICATION, TitledBorder.DEFAULT_POSITION, new Font("Segoe UI", Font.BOLD, 14)));

        String[] portCols = {"Symbol", "Shares Owned", "Avg Cost (₹)", "Current Price (₹)", "Total Value (₹)", "P/L (₹)"};
        portfolioTableModel = new DefaultTableModel(portCols, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        portfolioTable = new JTable(portfolioTableModel);
        styleTable(portfolioTable);

        JScrollPane portScroll = new JScrollPane(portfolioTable);
        portPanel.add(portScroll, BorderLayout.CENTER);

        JPanel portControls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        JButton sellBtn = createStyledButton("Sell Selected");
        portControls.add(sellBtn);
        portPanel.add(portControls, BorderLayout.SOUTH);

        splitPane.setTopComponent(marketPanel);
        splitPane.setBottomComponent(portPanel);
        
        frame.add(splitPane, BorderLayout.CENTER);

        // --- Event Listeners ---
        refreshBtn.addActionListener(e -> {
            for (Stock s : stocks) s.updatePriceRandomly();
            updateMarketTable();
            updatePortfolioTable();
            updateSummary();
        });

        buyBtn.addActionListener(e -> handleBuy());
        sellBtn.addActionListener(e -> handleSell());

        // --- Initial Data Load ---
        updateMarketTable();
        updatePortfolioTable();
        updateSummary();

        frame.setLocationRelativeTo(null); // Center on screen
        frame.setVisible(true);
    }

    private JLabel createStyledLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lbl.setHorizontalAlignment(SwingConstants.CENTER);
        return lbl;
    }
    
    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        return btn;
    }

    private void styleTable(JTable table) {
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(30);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.getTableHeader().setReorderingAllowed(false);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
    }

    private void updateMarketTable() {
        marketTableModel.setRowCount(0);
        for (Stock s : stocks) {
            marketTableModel.addRow(new Object[]{
                s.getSymbol(), s.getName(), String.format("%,.2f", s.getPrice())
            });
        }
    }

    private void updatePortfolioTable() {
        portfolioTableModel.setRowCount(0);
        for (String symbol : portfolio.getHoldings().keySet()) {
            int qty = portfolio.getQuantity(symbol);
            if (qty > 0) {
                Stock stock = getStockBySymbol(symbol);
                if (stock != null) {
                    double currentPrice = stock.getPrice();
                    double avgCost = portfolio.getAverageCost(symbol);
                    double totalVal = qty * currentPrice;
                    double pl = (currentPrice - avgCost) * qty;

                    portfolioTableModel.addRow(new Object[]{
                        symbol, qty, 
                        String.format("%,.2f", avgCost),
                        String.format("%,.2f", currentPrice),
                        String.format("%,.2f", totalVal),
                        String.format("%+,.2f", pl)
                    });
                }
            }
        }
    }

    private void updateSummary() {
        balanceLabel.setText(String.format("Cash Balance: ₹%,.2f", portfolio.getBalance()));
        totalValueLabel.setText(String.format("Total Value: ₹%,.2f", portfolio.calculateTotalValue(stocks)));
        
        double pl = portfolio.calculateProfitLoss(stocks);
        profitLossLabel.setText(String.format("Profit/Loss: ₹%+,.2f", pl));
        
        if (pl > 0) {
            profitLossLabel.setForeground(new Color(0, 150, 0)); // Darker green
        } else if (pl < 0) {
            profitLossLabel.setForeground(Color.RED);
        } else {
            profitLossLabel.setForeground(Color.BLACK);
        }
    }

    private Stock getStockBySymbol(String symbol) {
        for (Stock s : stocks) {
            if (s.getSymbol().equals(symbol)) return s;
        }
        return null;
    }

    private void handleBuy() {
        int row = marketTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(frame, "Please select a stock from the Market to buy.", "No Stock Selected", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String symbol = (String) marketTableModel.getValueAt(row, 0);
        Stock stock = getStockBySymbol(symbol);

        String qtyStr = JOptionPane.showInputDialog(frame, "Buying " + symbol + " at ₹" + String.format("%,.2f", stock.getPrice()) + "\n\nEnter quantity to buy:", "Buy Stock", JOptionPane.PLAIN_MESSAGE);
        
        if (qtyStr != null && !qtyStr.trim().isEmpty()) {
            try {
                int qty = Integer.parseInt(qtyStr.trim());
                if (portfolio.buy(stock, qty)) {
                    JOptionPane.showMessageDialog(frame, "Successfully bought " + qty + " shares of " + symbol + ".", "Transaction Success", JOptionPane.INFORMATION_MESSAGE);
                    updatePortfolioTable();
                    updateSummary();
                } else {
                    JOptionPane.showMessageDialog(frame, "Transaction failed!\nReason: Insufficient funds or invalid quantity.", "Transaction Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Please enter a valid whole number.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void handleSell() {
        int row = portfolioTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(frame, "Please select a stock from your Portfolio to sell.", "No Stock Selected", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String symbol = (String) portfolioTableModel.getValueAt(row, 0);
        Stock stock = getStockBySymbol(symbol);
        int maxShares = portfolio.getQuantity(symbol);

        String qtyStr = JOptionPane.showInputDialog(frame, "Selling " + symbol + " at ₹" + String.format("%,.2f", stock.getPrice()) + "\nYou own " + maxShares + " shares.\n\nEnter quantity to sell:", "Sell Stock", JOptionPane.PLAIN_MESSAGE);
        
        if (qtyStr != null && !qtyStr.trim().isEmpty()) {
            try {
                int qty = Integer.parseInt(qtyStr.trim());
                if (portfolio.sell(stock, qty)) {
                    JOptionPane.showMessageDialog(frame, "Successfully sold " + qty + " shares of " + symbol + ".", "Transaction Success", JOptionPane.INFORMATION_MESSAGE);
                    updatePortfolioTable();
                    updateSummary();
                } else {
                    JOptionPane.showMessageDialog(frame, "Transaction failed!\nReason: Not enough shares or invalid quantity.", "Transaction Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Please enter a valid whole number.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::new);
    }
}
