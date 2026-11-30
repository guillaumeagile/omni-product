package com.omniproduct.model;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;

@Embeddable
public class ProductOperations {
    @Embedded
    private ProductLogistics logistics = new ProductLogistics();
    @Embedded
    private ProductInventory inventory = new ProductInventory();

    public ProductOperations() {}

    public ProductOperations(Double kilos, String volume, Product.Warehouse warehouse,
                             Integer quantity, Integer stock) {
        this.logistics = new ProductLogistics(kilos, volume, warehouse);
        this.inventory = new ProductInventory(quantity, stock);
    }

    public ProductLogistics logistics() { return logistics; }
    public ProductInventory inventory() { return inventory; }
}
