package com.shwetha.finance_dashboard.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shwetha.finance_dashboard.entity.Portfolio;
import com.shwetha.finance_dashboard.service.PortfolioService;

@RestController
@RequestMapping("/portfolio")
public class PortfolioController {

    private final PortfolioService service;

    public PortfolioController(PortfolioService service) {
        this.service = service;
    }

    @GetMapping
    public List<Portfolio> getPortfolio() {
        return service.getAllStocks();
    }

    @PostMapping
    public Portfolio addPortfolio(
            @RequestBody Portfolio portfolio) {

        return service.addStock(portfolio);
    }

    @DeleteMapping("/{id}")
    public void deleteStock(@PathVariable Long id) {
        service.deleteStock(id);
    }

    @GetMapping("/value")
    public double getPortfolioValue() {
        return service.calculatePortfolioValue();
    }

    @GetMapping("/search/{stockName}")
    public Portfolio searchStock(
            @PathVariable String stockName) {

        return service.searchStock(stockName);
    }
}