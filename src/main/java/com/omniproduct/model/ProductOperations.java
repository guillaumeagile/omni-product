package com.omniproduct.model;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;

@Embeddable
public class ProductOperations {
    @Embedded
    private ProductLogistics logistics = new ProductLogistics();
    @Embedded
    private ProductStorage storage = new ProductStorage();

    public ProductOperations() {}

    public ProductOperations(Double kilos, String volume, Product.Warehouse warehouse,
                             Integer quantity, Integer stock) {
        this.logistics = new ProductLogistics(kilos, volume);
        this.storage = new ProductStorage(quantity, stock, warehouse);
    }

    public ProductLogistics logistics() { return logistics; }
    public ProductStorage storage() { return storage; }
}
