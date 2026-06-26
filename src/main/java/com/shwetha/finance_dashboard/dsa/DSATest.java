package com.shwetha.finance_dashboard.dsa;

public class DSATest {

    public static void main(String[] args) {
        System.out.println("\nPortfolio Optimization:");

Investment[] investments = {
        new Investment("AAPL", 20, 40),
        new Investment("NVDA", 30, 50),
        new Investment("TSLA", 10, 20),
        new Investment("MSFT", 25, 45)
};

PortfolioOptimizerDP optimizer =
        new PortfolioOptimizerDP();

int budget = 50;

int maxReturn =
        optimizer.maximizeReturn(
                investments,
                budget);

System.out.println(
        "Maximum Return = "
                + maxReturn
);

        // ==========================
        // HASHMAP TEST
        // ==========================

        PortfolioHashMap portfolio = new PortfolioHashMap();

        portfolio.addStock("AAPL", 10);
        portfolio.addStock("NVDA", 5);
        portfolio.addStock("TSLA", 8);

        System.out.println("Portfolio:");

        portfolio.displayPortfolio();

        System.out.println(
                "\nNVDA Shares = "
                        + portfolio.getShares("NVDA")
        );

        // ==========================
        // HEAP TEST
        // ==========================

        System.out.println("\nTop Gainers:");

        TopGainersHeap gainers = new TopGainersHeap();

        gainers.addStock("AAPL", 5);
        gainers.addStock("NVDA", 12);
        gainers.addStock("TSLA", 3);
        gainers.addStock("MSFT", 8);
        gainers.addStock("GOOGL", 15);

        gainers.displayTopGainers(3);

        // ==========================
        // GRAPH TEST
        // ==========================

        System.out.println("\nStock Recommendations:");

        StockGraph graph = new StockGraph();

        graph.addConnection("AMZN", "MSFT");
        graph.addConnection("AMZN", "GOOGL");
        graph.addConnection("GOOGL", "NVDA");

        graph.recommendStocksBFS("AMZN");
    }
}