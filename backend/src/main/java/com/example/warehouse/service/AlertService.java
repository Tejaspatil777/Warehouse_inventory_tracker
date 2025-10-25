package com.example.warehouse.service;

import com.example.warehouse.model.Product;
import org.springframework.stereotype.Service;

@Service
public class AlertService {
    public void sendLowStockAlert(Product p) {
        System.out.printf("ALERT: Low stock for %s (id=%d) — only %d left (threshold=%d)%n",
                p.getName(), p.getId(), p.getQuantity(), p.getReorderThreshold());
    }
}
