package com.example.warehouse.events;

import com.example.warehouse.model.Product;
import org.springframework.context.ApplicationEvent;

public class LowStockEvent extends ApplicationEvent {
    private final Product product;

    public LowStockEvent(Object source, Product product) {
        super(source);
        this.product = product;
    }

    public Product getProduct() { return product; }
}
