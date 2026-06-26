package com.shwetha.finance_dashboard.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.shwetha.finance_dashboard.entity.Portfolio;
import com.shwetha.finance_dashboard.repository.PortfolioRepository;

@Service
public class PortfolioService {

    private final PortfolioRepository repository;

    public PortfolioService(PortfolioRepository repository) {
        this.repository = repository;
    }

    public List<Portfolio> getAllStocks() {
        return repository.findAll();
    }

    public Portfolio addStock(Portfolio portfolio) {
        return repository.save(portfolio);
    }

    public void deleteStock(Long id) {
        repository.deleteById(id);
    }

    public double calculatePortfolioValue() {

        return repository.findAll()
                .stream()
                .mapToDouble(stock -> {

                    double price = switch (stock.getStockName().toUpperCase()) {
                        case "AAPL" -> 200;
                        case "NVDA" -> 150;
                        case "TSLA" -> 300;
                        case "MSFT" -> 450;
                        default -> 100;
                    };

                    return stock.getShares() * price;
                })
                .sum();
    }

    public Portfolio searchStock(String stockName) {

        System.out.println("Searching for: " + stockName);

        List<Portfolio> stocks = repository.findAll();

        System.out.println(stocks);

        for (Portfolio stock : stocks) {

            if (stock.getStockName()
                    .equalsIgnoreCase(stockName)) {

                System.out.println(
                        "Found: " + stock.getStockName());

                return stock;
            }
        }

        System.out.println("Stock not found");

        return null;
    }
}