package com.omniproduct.persistence;

import jakarta.persistence.*;

@Entity
@Table(name = "product_stock")
public class ProductStockEntity {

    @Id
    private String productId;

    private Integer quantity;
    private Integer stock;

    @Embedded
    private WarehouseEmbeddable warehouse;

    public ProductStockEntity() {}

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public WarehouseEmbeddable getWarehouse() { return warehouse; }
    public void setWarehouse(WarehouseEmbeddable warehouse) { this.warehouse = warehouse; }

    @Embeddable
    public static class WarehouseEmbeddable {
        private String location;

        public WarehouseEmbeddable() {}

        public String getLocation() { return location; }
        public void setLocation(String location) { this.location = location; }
    }
}
