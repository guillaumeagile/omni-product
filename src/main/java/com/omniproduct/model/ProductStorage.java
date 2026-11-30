package com.omniproduct.model;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;

@Embeddable
public class ProductStorage {
    private Integer quantity;
    private Integer stock;
    @Embedded
    private Product.Warehouse warehouse;

    public ProductStorage() {}
    public ProductStorage(Integer quantity, Integer stock, Product.Warehouse warehouse) {
        this.quantity = quantity;
        this.stock = stock;
        this.warehouse = warehouse;
    }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
    public Product.Warehouse getWarehouse() { return warehouse; }
    public void setWarehouse(Product.Warehouse warehouse) { this.warehouse = warehouse; }
}
