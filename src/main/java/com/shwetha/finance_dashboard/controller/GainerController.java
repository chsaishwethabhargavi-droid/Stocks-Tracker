package com.shwetha.finance_dashboard.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GainerController {

    @GetMapping("/gainers")
    public String[] getTopGainers() {

        return new String[]{
                "GOOGL : 15%",
                "NVDA : 12%",
                "MSFT : 8%"
        };
    }
}