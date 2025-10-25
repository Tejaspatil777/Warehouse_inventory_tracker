package com.example.warehouse.exception;

public class InsufficientStockException extends Exception {
    public InsufficientStockException(String msg) { super(msg); }
}
