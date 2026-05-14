package Day11_12;

import java.util.Scanner;

public class StockAccountMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StockPortfolio portfolio = new StockPortfolio();

        System.out.println("Welcome to Stock Account Management");

        System.out.print("Enter Number of Stocks: ");

        int n = sc.nextInt();

        for(int i = 1; i <= n; i++) {

            sc.nextLine();

            System.out.println("\nEnter Details for Stock " + i);

            System.out.print("Stock Name: ");
            String name = sc.nextLine();

            System.out.print("Number of Shares: ");
            int shares = sc.nextInt();

            System.out.print("Share Price: ");
            double price = sc.nextDouble();

            Stock stock = new Stock(name, shares, price);

            portfolio.addStock(stock);
        }

        portfolio.printReport();
    }
}
