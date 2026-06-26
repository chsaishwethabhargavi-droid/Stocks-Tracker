package com.shwetha.finance_dashboard.dsa;

public class Investment {

    private String stock;
    private int cost;
    private int expectedReturn;

    public Investment(String stock, int cost, int expectedReturn) {
        this.stock = stock;
        this.cost = cost;
        this.expectedReturn = expectedReturn;
    }

    public String getStock() {
        return stock;
    }

    public int getCost() {
        return cost;
    }

    public int getExpectedReturn() {
        return expectedReturn;
    }
}