package com.shwetha.finance_dashboard.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

import org.springframework.stereotype.Service;

import com.shwetha.finance_dashboard.dsa.Stock;

@Service
public class TopGainersService {

    public List<Stock> getTopGainers() {

        PriorityQueue<Stock> pq =
                new PriorityQueue<>(
                        Comparator.comparingDouble(
                                Stock::getGain
                        ).reversed()
                );

        pq.add(new Stock("GOOGL", 15));
        pq.add(new Stock("NVDA", 12));
        pq.add(new Stock("MSFT", 8));
        pq.add(new Stock("AAPL", 6));

        List<Stock> result =
                new ArrayList<>();

        while (!pq.isEmpty()) {
            result.add(pq.poll());
        }

        return result;
    }
}