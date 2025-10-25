package com.example.warehouse.persistence;

import com.example.warehouse.model.Product;
import com.example.warehouse.service.WarehouseService;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
public class WarehousePersistence {
    private final WarehouseService service;
    private final File file = new File("warehouse-data.csv");

    public WarehousePersistence(WarehouseService service) {
        this.service = service;
    }

    @PostConstruct
    public void load() {
        if (!file.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            List<Product> list = new ArrayList<>();
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                int qty = Integer.parseInt(parts[2]);
                int thr = Integer.parseInt(parts[3]);
                Product p = new Product(id, name, qty, thr);
                list.add(p);
            }
            for (Product p : list) {
                try { service.addProduct(p); } catch (Exception e) { /* ignore duplicates */ }
            }
            System.out.println("Loaded " + list.size() + " products from persistence.");
        } catch (Exception e) {
            System.err.println("Failed to load persistence: " + e.getMessage());
        }
    }

    @PreDestroy
    public void save() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            for (Map.Entry<Integer, Product> e : service.getProductsMap().entrySet()) {
                Product p = e.getValue();
                pw.printf("%d,%s,%d,%d%n", p.getId(), p.getName(), p.getQuantity(), p.getReorderThreshold());
            }
            System.out.println("Saved products to " + file.getName());
        } catch (IOException ex) {
            System.err.println("Failed to save persistence: " + ex.getMessage());
        }
    }
}
