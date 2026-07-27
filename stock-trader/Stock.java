public class Stock {
    private String symbol;
    private String name;
    private double price;

    public Stock(String symbol, String name, double initialPrice) {
        this.symbol = symbol;
        this.name = name;
        this.price = initialPrice;
    }

    public String getSymbol() { 
        return symbol; 
    }
    
    public String getName() { 
        return name; 
    }
    
    public double getPrice() { 
        return price; 
    }

    public void updatePriceRandomly() {
        // Change price randomly by ±5%
        double changePercent = (Math.random() * 10) - 5; // Generates a number between -5.0 and +5.0
        this.price = this.price * (1 + (changePercent / 100));
        
        // Ensure price doesn't drop to 0 or negative
        if (this.price < 1.0) {
            this.price = 1.0;
        }
    }
}
