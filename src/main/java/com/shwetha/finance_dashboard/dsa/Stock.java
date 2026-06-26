package com.shwetha.finance_dashboard.dsa;

public class Stock {

    private String name;
    private double gain;

    public Stock(String name, double gain) {
        this.name = name;
        this.gain = gain;
    }

    public String getName() {
        return name;
    }

    public double getGain() {
        return gain;
    }
}