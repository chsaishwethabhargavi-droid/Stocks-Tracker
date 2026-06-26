package com.shwetha.finance_dashboard.dsa;

public class StockGain {

    private String stockName;
    private double gain;

    public StockGain(String stockName, double gain) {
        this.stockName = stockName;
        this.gain = gain;
    }

    public String getStockName() {
        return stockName;
    }

    public double getGain() {
        return gain;
    }
}