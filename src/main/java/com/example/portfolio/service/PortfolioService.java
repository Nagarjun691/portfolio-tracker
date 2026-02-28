package com.example.portfolio.service;

import com.example.portfolio.entity.Portfolio;
import com.example.portfolio.repository.PortfolioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PortfolioService {

    private final PortfolioRepository repository;

    public PortfolioService(PortfolioRepository repository) {
        this.repository = repository;
    }

    public Portfolio save(Portfolio portfolio) {
        return repository.save(portfolio);
    }

    public List<Portfolio> getAll() {
        return repository.findAll();
    }

    public Portfolio getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Not Found"));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}