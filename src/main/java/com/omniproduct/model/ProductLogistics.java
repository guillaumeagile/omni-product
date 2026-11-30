package com.omniproduct.model;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;

@Embeddable
public class ProductLogistics {
    private Double kilos;
    private String volume;

    public ProductLogistics() {}

    public ProductLogistics(Double kilos, String volume) {
        this.kilos = kilos;
        this.volume = volume;
    }

    public Double getKilos() { return kilos; }
    public void setKilos(Double kilos) { this.kilos = kilos; }
    public String getVolume() { return volume; }
    public void setVolume(String volume) { this.volume = volume; }
}
