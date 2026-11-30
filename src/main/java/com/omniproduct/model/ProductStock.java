package com.omniproduct.model;

import jakarta.persistence.*;

/** Contexte Storage : quantités et entrepôt d'un produit. */
@Entity
@Table(name = "product_stock")
public class ProductStock {

    @Id
    private String productId;

    private Integer quantity;
    private Integer stock;

    @Embedded
    private Product.Warehouse warehouse;

    public ProductStock() {}

    public ProductStock(String productId, Integer quantity, Integer stock, Product.Warehouse warehouse) {
        this.productId = productId;
        this.quantity = quantity;
        this.stock = stock;
        this.warehouse = warehouse;
    }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public Product.Warehouse getWarehouse() { return warehouse; }
    public void setWarehouse(Product.Warehouse warehouse) { this.warehouse = warehouse; }
}
