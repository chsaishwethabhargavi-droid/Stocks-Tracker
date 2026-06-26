package com.shwetha.finance_dashboard.dsa;

import java.util.HashMap;

public class PortfolioHashMap {

    private HashMap<String, Integer> portfolio;

    public PortfolioHashMap() {
        portfolio = new HashMap<>();
    }

    public void addStock(String symbol, int shares) {
        portfolio.put(symbol,
                portfolio.getOrDefault(symbol, 0) + shares);
    }

    public void removeStock(String symbol) {
        portfolio.remove(symbol);
    }

    public int getShares(String symbol) {
        return portfolio.getOrDefault(symbol, 0);
    }

    public void displayPortfolio() {
        for (String stock : portfolio.keySet()) {
            System.out.println(stock + " : "
                    + portfolio.get(stock) + " shares");
        }
    }
}