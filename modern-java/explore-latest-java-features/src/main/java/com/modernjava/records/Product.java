package com.modernjava.records;

import java.math.BigDecimal;

public record Product(String name, BigDecimal cost, String category) {
    public Product {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be null or blank");
        }
        if (cost == null || cost.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Product cost cannot be null or negative");
        }
    }
    public Product(String name, BigDecimal cost) {
        this(name, cost, "General");
    }
}

