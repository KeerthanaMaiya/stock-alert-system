package com.alert;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/alerts")
public class AlertController {
    
    @PostMapping
    public String createAlert(@RequestBody AlertRequest request) {
        return "Alert created for " + request.getSymbol() + 
               " at target price: " + request.getTargetPrice();
    }
    
    public static class AlertRequest {
        private String symbol;
        private double targetPrice;
        
        public String getSymbol() { return symbol; }
        public void setSymbol(String symbol) { this.symbol = symbol; }
        public double getTargetPrice() { return targetPrice; }
        public void setTargetPrice(double targetPrice) { this.targetPrice = targetPrice; }
    }
}