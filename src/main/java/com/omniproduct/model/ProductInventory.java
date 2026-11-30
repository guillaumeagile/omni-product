package com.omniproduct.model;

import jakarta.persistence.Embeddable;

@Embeddable
public class ProductInventory {
    private Integer quantity;
    private Integer stock;

    public ProductInventory() {}

    public ProductInventory(Integer quantity, Integer stock) {
        this.quantity = quantity;
        this.stock = stock;
    }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
}
