package Day11_12;

import java.util.ArrayList;

class StockPortfolio {

    ArrayList<Stock> stocks = new ArrayList<>();

    // Add Stock
    public void addStock(Stock stock) {

        stocks.add(stock);
    }

    // Display Report
    public void printReport() {

        double totalPortfolioValue = 0;

        System.out.println("\n====== STOCK REPORT ======");

        for(Stock stock : stocks) {

            stock.displayStock();

            totalPortfolioValue += stock.calculateValue();
        }

        System.out.println("\nTotal Stock Value = " +
                totalPortfolioValue);
    }
}
