package com.shwetha.finance_dashboard.repository;

import com.shwetha.finance_dashboard.entity.Portfolio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PortfolioRepository
        extends JpaRepository<Portfolio, Long> {
}