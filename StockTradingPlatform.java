import java.util.*;

// Stock class
class Stock {
    String symbol;
    double price;

    Stock(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }

    void updatePrice(double newPrice) {
        price = newPrice;
    }
}

// Portfolio class
class Portfolio {
    Map<String, Integer> holdings = new HashMap<>();
    double balance = 10000.0;

    void buyStock(Stock stock, int quantity) {
        double cost = stock.price * quantity;
        if (cost <= balance) {
            holdings.put(stock.symbol,
                    holdings.getOrDefault(stock.symbol, 0) + quantity);
            balance -= cost;
            System.out.println("Bought " + quantity + " shares of " + stock.symbol);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    void sellStock(Stock stock, int quantity) {
        int owned = holdings.getOrDefault(stock.symbol, 0);
        if (owned >= quantity) {
            holdings.put(stock.symbol, owned - quantity);
            balance += stock.price * quantity;
            System.out.println("Sold " + quantity + " shares of " + stock.symbol);
        } else {
            System.out.println("Not enough shares to sell!");
        }
    }

    void displayPortfolio() {
        System.out.println("\nPortfolio Holdings:");
        for (String stock : holdings.keySet()) {
            System.out.println(stock + " : " + holdings.get(stock) + " shares");
        }
        System.out.println("Balance: ₹" + balance);
    }
}

// Main class
public class StockTradingPlatform {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Stock apple = new Stock("AAPL", 150);
        Stock google = new Stock("GOOG", 2800);

        Portfolio portfolio = new Portfolio();

        while (true) {
            System.out.println("\n--- Stock Trading Platform ---");
            System.out.println("1. View Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("AAPL Price: ₹" + apple.price);
                    System.out.println("GOOG Price: ₹" + google.price);
                    break;

                case 2:
                    System.out.print("Enter stock (AAPL/GOOG): ");
                    String buyStock = sc.next();
                    System.out.print("Quantity: ");
                    int buyQty = sc.nextInt();

                    if (buyStock.equalsIgnoreCase("AAPL"))
                        portfolio.buyStock(apple, buyQty);
                    else if (buyStock.equalsIgnoreCase("GOOG"))
                        portfolio.buyStock(google, buyQty);
                    else
                        System.out.println("Invalid stock!");
                    break;

                case 3:
                    System.out.print("Enter stock (AAPL/GOOG): ");
                    String sellStock = sc.next();
                    System.out.print("Quantity: ");
                    int sellQty = sc.nextInt();

                    if (sellStock.equalsIgnoreCase("AAPL"))
                        portfolio.sellStock(apple, sellQty);
                    else if (sellStock.equalsIgnoreCase("GOOG"))
                        portfolio.sellStock(google, sellQty);
                    else
                        System.out.println("Invalid stock!");
                    break;

                case 4:
                    portfolio.displayPortfolio();
                    break;

                case 5:
                    System.out.println("Thank you for trading!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}