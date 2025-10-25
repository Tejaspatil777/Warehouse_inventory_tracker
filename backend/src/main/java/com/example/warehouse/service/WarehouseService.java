package com.example.warehouse.service;

import com.example.warehouse.model.Product;
import com.example.warehouse.events.LowStockEvent;
import com.example.warehouse.exception.InsufficientStockException;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class WarehouseService {
    private final Map<Integer, Product> products = new ConcurrentHashMap<>();
    private final ApplicationEventPublisher publisher;

    public WarehouseService(ApplicationEventPublisher publisher) {
        this.publisher = publisher;
    }

    public void addProduct(Product p) {
        if (products.putIfAbsent(p.getId(), p) != null) {
            throw new IllegalArgumentException("Product id already exists: " + p.getId());
        }
    }

    public Collection<Product> listProducts() { return products.values(); }

    public Product getProduct(int id) {
        Product p = products.get(id);
        if (p == null) throw new RuntimeException("Product not found: " + id);
        return p;
    }

    public synchronized void receiveShipment(int id, int amount) {
        if (amount <= 0) throw new IllegalArgumentException("amount > 0 required");
        Product p = getProduct(id);
        synchronized (p) {
            p.setQuantity(p.getQuantity() + amount);
            if (p.getQuantity() < p.getReorderThreshold()) {
                publisher.publishEvent(new LowStockEvent(this, p));
            }
        }
    }

    public synchronized void fulfillOrder(int id, int amount) throws InsufficientStockException {
        if (amount <= 0) throw new IllegalArgumentException("amount > 0 required");
        Product p = getProduct(id);
        synchronized (p) {
            if (p.getQuantity() < amount) throw new InsufficientStockException("Insufficient stock");
            p.setQuantity(p.getQuantity() - amount);
            if (p.getQuantity() < p.getReorderThreshold()) {
                publisher.publishEvent(new LowStockEvent(this, p));
            }
        }
    }

    public Map<Integer, Product> getProductsMap() { return products; }
}
