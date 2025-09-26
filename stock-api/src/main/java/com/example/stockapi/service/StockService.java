package com.example.stockapi.service;

import com.example.stockapi.model.Stock;
import com.example.stockapi.repository.StockRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StockService {
    private final StockRepository stockRepository;

    public StockService(StockRepository stockRepository) {
        this.stockRepository = stockRepository;
    }

    public List<Stock> getAllStocks() {
        return stockRepository.findAll();
    }

    public Stock getStockById(Long id) {
        return stockRepository.findById(id).orElse(null);
    }

    public Stock addStock(Stock stock) {
        return stockRepository.save(stock);
    }

    public Stock updateStock(Long id, Stock stock) {
        Stock existing = stockRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setSymbol(stock.getSymbol());
            existing.setCompanyName(stock.getCompanyName());
            existing.setPrice(stock.getPrice());
            return stockRepository.save(existing);
        }
        return null;
    }

    public void deleteStock(Long id) {
        stockRepository.deleteById(id);
    }
}
