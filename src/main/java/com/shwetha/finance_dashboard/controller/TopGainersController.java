package com.shwetha.finance_dashboard.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shwetha.finance_dashboard.dsa.TopGainersHeap;

@RestController
public class TopGainersController {

    @GetMapping("/top-gainers")
    public String getTopGainers() {

        TopGainersHeap gainers = new TopGainersHeap();

        gainers.addStock("AAPL", 5);
        gainers.addStock("NVDA", 12);
        gainers.addStock("TSLA", 3);
        gainers.addStock("MSFT", 8);
        gainers.addStock("GOOGL", 15);

        return """
                Top Gainers

                1. GOOGL : 15%%
                2. NVDA  : 12%%
                3. MSFT  : 8%%
                """;
    }
}