import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Random;

class Stock {
    String symbol;
    String name;
    double price;

    Stock(String symbol, String name, double price) {
        this.symbol = symbol;
        this.name = name;
        this.price = price;
    }
}

public class StockTrading {

    static Scanner sc = new Scanner(System.in);

    static HashMap<String, Stock> market = new HashMap<>();
    static HashMap<String, Integer> portfolio = new HashMap<>();

    static double balance = 10000.0;
    static final double INITIAL_BALANCE = 10000.0;

    public static void main(String[] args) {

        market.put("AAPL", new Stock("AAPL", "Apple", 180));
        market.put("GOOG", new Stock("GOOG", "Google", 150));
        market.put("AMZN", new Stock("AMZN", "Amazon", 170));
        market.put("MSFT", new Stock("MSFT", "Microsoft", 400));
        market.put("TSLA", new Stock("TSLA", "Tesla", 250));

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("      STOCK TRADING PLATFORM");
            System.out.println("================================");
            System.out.printf("Available Balance: $%.2f%n", balance);

            System.out.println("\n1. Display Stock Market");
            System.out.println("2. Buy Stocks");
            System.out.println("3. Sell Stocks");
            System.out.println("4. View Portfolio");
            System.out.println("5. Simulate Market Price Change");
            System.out.println("6. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    displayMarket();
                    break;

                case 2:
                    buyStock();
                    break;

                case 3:
                    sellStock();
                    break;

                case 4:
                    viewPortfolio();
                    break;

                case 5:
                    updatePrices();
                    break;

                case 6:
                    System.out.println("Thank you for using Stock Trading Platform!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        sc.close();
    }

    static void displayMarket() {
        System.out.println("\n--- STOCK MARKET ---");

        for (Stock s : market.values()) {
            System.out.printf("%s - %s : $%.2f%n",
                    s.symbol, s.name, s.price);
        }
    }

    static void buyStock() {
        displayMarket();

        System.out.print("\nEnter stock symbol to buy: ");
        String symbol = sc.next().toUpperCase();

        Stock s = market.get(symbol);

        if (s == null) {
            System.out.println("Stock not found!");
            return;
        }

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        if (quantity <= 0) {
            System.out.println("Quantity must be positive!");
            return;
        }

        double cost = s.price * quantity;

        if (cost > balance) {
            System.out.println("Insufficient balance!");
            return;
        }

        balance -= cost;

        portfolio.put(symbol,
                portfolio.getOrDefault(symbol, 0) + quantity);

        System.out.println("Stock purchased successfully!");
        System.out.printf("Total Cost: $%.2f%n", cost);
    }

    static void sellStock() {
        viewPortfolio();

        System.out.print("\nEnter stock symbol to sell: ");
        String symbol = sc.next().toUpperCase();

        if (!portfolio.containsKey(symbol)) {
            System.out.println("You do not own this stock!");
            return;
        }

        System.out.print("Enter quantity to sell: ");
        int quantity = sc.nextInt();

        int owned = portfolio.get(symbol);

        if (quantity <= 0 || quantity > owned) {
            System.out.println("Invalid quantity!");
            return;
        }

        Stock s = market.get(symbol);
        double amount = s.price * quantity;

        balance += amount;

        if (quantity == owned) {
            portfolio.remove(symbol);
        } else {
            portfolio.put(symbol, owned - quantity);
        }

        System.out.println("Stock sold successfully!");
        System.out.printf("Sale Amount: $%.2f%n", amount);
    }

    static void viewPortfolio() {
        System.out.println("\n--- YOUR PORTFOLIO ---");

        double totalValue = 0;

        if (portfolio.isEmpty()) {
            System.out.println("No stocks purchased yet.");
        }

        for (Map.Entry<String, Integer> entry : portfolio.entrySet()) {
            Stock s = market.get(entry.getKey());
            int quantity = entry.getValue();

            double value = s.price * quantity;
            totalValue += value;

            System.out.printf("%s | Quantity: %d | Value: $%.2f%n",
                    s.name, quantity, value);
        }

        double netWorth = balance + totalValue;
        double profitLoss = netWorth - INITIAL_BALANCE;

        System.out.printf("\nCash Balance: $%.2f%n", balance);
        System.out.printf("Stock Value: $%.2f%n", totalValue);
        System.out.printf("Total Portfolio Value: $%.2f%n", netWorth);
        System.out.printf("Profit / Loss: $%.2f%n", profitLoss);
    }

    static void updatePrices() {
        Random random = new Random();

        System.out.println("\n--- SIMULATED MARKET UPDATE ---");

        for (Stock s : market.values()) {
            double change = (random.nextDouble() * 0.10) - 0.05;
            s.price = s.price * (1 + change);

            System.out.printf("%s New Price: $%.2f%n",
                    s.symbol, s.price);
        }

        System.out.println("Market prices updated!");
    }
}