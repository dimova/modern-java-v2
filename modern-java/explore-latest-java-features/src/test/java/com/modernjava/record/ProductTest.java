package com.modernjava.record;

import com.modernjava.records.Product;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ProductTest {
    @Test
    void canonicalConstructorSetsAllComponents() {
        Product product = new Product("Laptop", new BigDecimal("999.99"), "Electronics");

        assertEquals("Laptop", product.name());
        assertEquals(new BigDecimal("999.99"), product.cost());
        assertEquals("Electronics", product.category());
    }

    @Test
    void convenienceConstructorUsesGeneralCategory() {
        Product product = new Product("Laptop", new BigDecimal("999.99"));

        assertEquals("Laptop", product.name());
        assertEquals(new BigDecimal("999.99"), product.cost());
        assertEquals("General", product.category());
    }

    @Test
    void allowsZeroCost() {
        Product product = new Product("Sample", BigDecimal.ZERO, "General");

        assertEquals(BigDecimal.ZERO, product.cost());
    }

    @Test
    void rejectsNullOrBlankName() {
        IllegalArgumentException nullNameException = assertThrows(
                IllegalArgumentException.class,
                () -> new Product(null, BigDecimal.ONE, "General"));
        IllegalArgumentException blankNameException = assertThrows(
                IllegalArgumentException.class,
                () -> new Product("  ", BigDecimal.ONE, "General"));

        assertEquals("Product name cannot be null or blank", nullNameException.getMessage());
        assertEquals("Product name cannot be null or blank", blankNameException.getMessage());
    }

    @Test
    void rejectsNullOrNegativeCost() {
        IllegalArgumentException nullCostException = assertThrows(
                IllegalArgumentException.class,
                () -> new Product("Sample", null, "General"));
        IllegalArgumentException negativeCostException = assertThrows(
                IllegalArgumentException.class,
                () -> new Product("Sample", new BigDecimal("-0.01"), "General"));

        assertEquals("Product cost cannot be null or negative", nullCostException.getMessage());
        assertEquals("Product cost cannot be null or negative", negativeCostException.getMessage());
    }

    @Test
    void usesValueBasedEqualityAndHashCode() {
        Product product = new Product("Laptop", new BigDecimal("999.99"), "Electronics");
        Product sameProduct = new Product("Laptop", new BigDecimal("999.99"), "Electronics");
        Product differentProduct = new Product("Laptop", new BigDecimal("999.99"), "Computers");

        assertEquals(product, sameProduct);
        assertEquals(product.hashCode(), sameProduct.hashCode());
        assertNotEquals(product, differentProduct);
    }

}