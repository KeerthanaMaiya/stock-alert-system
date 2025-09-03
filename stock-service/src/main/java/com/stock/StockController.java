package com.stock;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/stocks")
public class StockController {
    
    @GetMapping("/{symbol}")
    public Stock getStockPrice(@PathVariable String symbol) {
        double price = fetchStockPrice(symbol);
        return new Stock(symbol, price);
    }
    
    private double fetchStockPrice(String symbol) {
        // Simulated stock price fetching
        return Math.random() * 1000;
    }
    
    public static class Stock {
        private String symbol;
        private double price;
        
        public Stock(String symbol, double price) {
            this.symbol = symbol;
            this.price = price;
        }
        
        public String getSymbol() { return symbol; }
        public double getPrice() { return price; }
    }
}