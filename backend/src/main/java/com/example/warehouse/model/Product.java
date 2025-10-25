package com.example.warehouse.model;

public class Product {
    private int id;
    private String name;
    private int quantity;
    private int reorderThreshold;

    public Product() {}

    public Product(int id, String name, int quantity, int reorderThreshold) {
        this.id = id; this.name = name; this.quantity = quantity; this.reorderThreshold = reorderThreshold;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public synchronized int getQuantity() { return quantity; }
    public synchronized void setQuantity(int quantity) { this.quantity = quantity; }
    public synchronized int getReorderThreshold() { return reorderThreshold; }
    public synchronized void setReorderThreshold(int reorderThreshold) { this.reorderThreshold = reorderThreshold; }

    @Override
    public String toString() {
        return String.format("Product{id=%d,name='%s',qty=%d,threshold=%d}", id, name, quantity, reorderThreshold);
    }
}
