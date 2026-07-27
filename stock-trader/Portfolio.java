import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Portfolio {
    private double balance;
    private double initialBalance;
    private Map<String, Integer> holdings; // Symbol -> Quantity
    private Map<String, Double> totalCost; // Symbol -> Total cost basis

    public Portfolio(double initialBalance) {
        this.initialBalance = initialBalance;
        this.balance = initialBalance;
        this.holdings = new HashMap<>();
        this.totalCost = new HashMap<>();
    }

    public double getBalance() { 
        return balance; 
    }
    
    public double getInitialBalance() { 
        return initialBalance; 
    }
    
    public int getQuantity(String symbol) { 
        return holdings.getOrDefault(symbol, 0); 
    }
    
    public double getAverageCost(String symbol) {
        int qty = getQuantity(symbol);
        return qty == 0 ? 0.0 : totalCost.getOrDefault(symbol, 0.0) / qty;
    }

    public boolean buy(Stock stock, int quantity) {
        if (quantity <= 0) return false;
        
        double cost = stock.getPrice() * quantity;
        if (cost > balance) return false; // Insufficient funds

        balance -= cost;
        holdings.put(stock.getSymbol(), getQuantity(stock.getSymbol()) + quantity);
        totalCost.put(stock.getSymbol(), totalCost.getOrDefault(stock.getSymbol(), 0.0) + cost);
        
        return true;
    }

    public boolean sell(Stock stock, int quantity) {
        if (quantity <= 0) return false;
        
        int currentQty = getQuantity(stock.getSymbol());
        if (quantity > currentQty) return false; // Not enough shares to sell

        double revenue = stock.getPrice() * quantity;
        balance += revenue;

        // Update cost basis proportionally
        double avgCost = getAverageCost(stock.getSymbol());
        double costReduction = avgCost * quantity;

        holdings.put(stock.getSymbol(), currentQty - quantity);
        totalCost.put(stock.getSymbol(), totalCost.get(stock.getSymbol()) - costReduction);

        if (getQuantity(stock.getSymbol()) == 0) {
            totalCost.put(stock.getSymbol(), 0.0);
        }

        return true;
    }

    public double calculateTotalValue(List<Stock> marketStocks) {
        double totalValue = balance;
        for (Stock s : marketStocks) {
            totalValue += getQuantity(s.getSymbol()) * s.getPrice();
        }
        return totalValue;
    }

    public double calculateProfitLoss(List<Stock> marketStocks) {
        return calculateTotalValue(marketStocks) - initialBalance;
    }
    
    public Map<String, Integer> getHoldings() { 
        return holdings; 
    }
}
