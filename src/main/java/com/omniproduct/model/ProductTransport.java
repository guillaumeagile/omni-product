package com.omniproduct.model;

import jakarta.persistence.*;

/** Contexte Transport : poids et volume d'un produit. */
@Entity
@Table(name = "product_transport")
public class ProductTransport {

    @Id
    private String productId;

    private Double kilos;
    private String volume;

    public ProductTransport() {}

    public ProductTransport(String productId, Double kilos, String volume) {
        this.productId = productId;
        this.kilos = kilos;
        this.volume = volume;
    }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public Double getKilos() { return kilos; }
    public void setKilos(Double kilos) { this.kilos = kilos; }

    public String getVolume() { return volume; }
    public void setVolume(String volume) { this.volume = volume; }
}
