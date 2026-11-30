package com.omniproduct.persistence;

import jakarta.persistence.*;

@Entity
@Table(name = "product_transport")
public class ProductTransportEntity {

    @Id
    private String productId;

    private Double kilos;
    private String volume;

    public ProductTransportEntity() {}

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public Double getKilos() { return kilos; }
    public void setKilos(Double kilos) { this.kilos = kilos; }

    public String getVolume() { return volume; }
    public void setVolume(String volume) { this.volume = volume; }
}
