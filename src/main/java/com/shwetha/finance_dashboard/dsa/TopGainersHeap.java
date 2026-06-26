package com.shwetha.finance_dashboard.dsa;

import java.util.PriorityQueue;

public class TopGainersHeap {

    private PriorityQueue<StockGain> heap;

    public TopGainersHeap() {

        heap = new PriorityQueue<>(
                (a, b) -> Double.compare(
                        b.getGain(),
                        a.getGain())
        );
    }

    public void addStock(
            String stockName,
            double gain) {

        heap.offer(
                new StockGain(
                        stockName,
                        gain));
    }

    public void displayTopGainers(int k) {

        PriorityQueue<StockGain> temp =
                new PriorityQueue<>(heap);

        for (int i = 0;
             i < k && !temp.isEmpty();
             i++) {

            StockGain stock =
                    temp.poll();

            System.out.println(
                    stock.getStockName()
                            + " : "
                            + stock.getGain()
                            + "%"
            );
        }
    }
}