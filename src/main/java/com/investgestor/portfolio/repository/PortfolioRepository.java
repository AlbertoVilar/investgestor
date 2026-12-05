package com.investgestor.portfolio.repository;

import com.investgestor.portfolio.entity.Portfolio;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface PortfolioRepository extends JpaRepository<Portfolio, UUID> {
    List<Portfolio> findAllByOwnerEmailAndStatusOrderByCreatedAtAsc(String email, String status);
}
