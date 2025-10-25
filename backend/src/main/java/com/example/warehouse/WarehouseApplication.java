package com.example.warehouse;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import com.example.warehouse.events.LowStockEvent;
import com.example.warehouse.service.AlertService;
import org.springframework.context.ApplicationListener;

@SpringBootApplication
public class WarehouseApplication {
    public static void main(String[] args) {
        SpringApplication.run(WarehouseApplication.class, args);
    }

    @Bean
    public ApplicationListener<LowStockEvent> lowStockListener(AlertService alertService) {
        return event -> alertService.sendLowStockAlert(event.getProduct());
    }
}
