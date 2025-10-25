package com.example.warehouse.controller;

import com.example.warehouse.model.Product;
import com.example.warehouse.service.WarehouseService;
import com.example.warehouse.exception.InsufficientStockException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/api/inventory")
@CrossOrigin(origins = "*")
public class InventoryController {
    private final WarehouseService service;

    public InventoryController(WarehouseService service) { this.service = service; }

    @GetMapping("/products")
    public Collection<Product> list() { return service.listProducts(); }

    @PostMapping("/products")
    public ResponseEntity<String> addProduct(@RequestBody Product p) {
        service.addProduct(p);
        return ResponseEntity.ok("created");
    }

    @PostMapping("/products/{id}/receive")
    public ResponseEntity<String> receive(@PathVariable int id, @RequestParam int amount) {
        service.receiveShipment(id, amount);
        return ResponseEntity.ok("received");
    }

    @PostMapping("/products/{id}/fulfill")
    public ResponseEntity<String> fulfill(@PathVariable int id, @RequestParam int amount) {
        try {
            service.fulfillOrder(id, amount);
            return ResponseEntity.ok("fulfilled");
        } catch (InsufficientStockException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // from the frontend folder
    // cd G:\warehouse-inventory-tracker\warehouse-inventory-tracker\frontend
    // npm install
    // npm run build

    // then copy the build output to the backend static folder
    // (Vite writes to a `dist/` directory by default)
    // copy contents of dist into backend's resources/static
    // Remove-Item -Recurse -Force G:\warehouse-inventory-tracker\warehouse-inventory-tracker\backend\src\main\resources\static\* -ErrorAction SilentlyContinue
    // Copy-Item -Recurse -Force .\dist\* G:\warehouse-inventory-tracker\warehouse-inventory-tracker\backend\src\main\resources\static\
    // cd G:\warehouse-inventory-tracker\warehouse-inventory-tracker\backend
    // mvn spring-boot:run
}
