package Day11_12;

class Stock {

    String stockName;
    int numberOfShares;
    double sharePrice;

    // Constructor
    Stock(String stockName, int numberOfShares, double sharePrice) {

        this.stockName = stockName;
        this.numberOfShares = numberOfShares;
        this.sharePrice = sharePrice;
    }

    // Calculate Stock Value
    public double calculateValue() {

        return numberOfShares * sharePrice;
    }

    // Display Stock Details
    public void displayStock() {

        System.out.println("--------------------------");

        System.out.println("Stock Name      : " + stockName);
        System.out.println("Number of Share : " + numberOfShares);
        System.out.println("Share Price     : " + sharePrice);

        System.out.println("Total Value     : " + calculateValue());
    }
}
