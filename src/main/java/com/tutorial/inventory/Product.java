package com.tutorial.inventory;

import java.math.BigDecimal;

public class Product {
    private final String name;
    private final String sku;
    private final BigDecimal price;
    private int quantity;

    public Product(String name, String sku, BigDecimal price, int quantity) {
        this.name = name;
        this.sku = sku;
        this.price = price;
        this.quantity = quantity;
    }


    public String getName() {
        return name;
    }

    public String getSku() {
        return sku;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public int setQuantity(int quantity) {
        this.quantity = quantity;
        return this.quantity;
    }

}
