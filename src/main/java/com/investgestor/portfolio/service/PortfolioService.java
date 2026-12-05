package com.investgestor.portfolio.service;

import com.investgestor.portfolio.dto.PortfolioView;
import com.investgestor.portfolio.entity.Portfolio;
import com.investgestor.portfolio.repository.PortfolioRepository;
import com.investgestor.user.entity.UserAccount;
import com.investgestor.user.repository.UserAccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class PortfolioService {
    private final PortfolioRepository portfolios;
    private final UserAccountRepository users;

    public PortfolioService(PortfolioRepository portfolios, UserAccountRepository users) {
        this.portfolios = portfolios;
        this.users = users;
    }

    @Transactional(readOnly = true)
    public List<PortfolioView> listForOwner(String email) {
        return portfolios.findAllByOwnerEmailAndStatusOrderByCreatedAtAsc(email, "ACTIVE").stream()
                .map(portfolio -> new PortfolioView(portfolio.getName(), portfolio.getBaseCurrency()))
                .toList();
    }

    @Transactional
    public void create(String email, String name, String currency) {
        UserAccount owner = users.findByEmail(email)
                .orElseThrow(() -> new IllegalStateException("Authenticated account no longer exists."));
        portfolios.save(new Portfolio(owner, name.trim(), currency.trim().toUpperCase()));
    }
}
