package com.omniproduct.model;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;

@Embeddable
public class ProductLogistics {
    private Double kilos;
    private String volume;
    @Embedded
    private Product.Warehouse warehouse;

    public ProductLogistics() {}

    public ProductLogistics(Double kilos, String volume, Product.Warehouse warehouse) {
        this.kilos = kilos;
        this.volume = volume;
        this.warehouse = warehouse;
    }

    public Double getKilos() { return kilos; }
    public void setKilos(Double kilos) { this.kilos = kilos; }
    public String getVolume() { return volume; }
    public void setVolume(String volume) { this.volume = volume; }
    public Product.Warehouse getWarehouse() { return warehouse; }
    public void setWarehouse(Product.Warehouse warehouse) { this.warehouse = warehouse; }
}
