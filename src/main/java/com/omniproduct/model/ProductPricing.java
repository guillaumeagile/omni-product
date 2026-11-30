package com.omniproduct.model;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;

@Embeddable
public class ProductPricing {
    @Embedded
    private Product.Price price;

    public ProductPricing() {}
    public ProductPricing(Product.Price price) { this.price = price; }
    public Product.Price getPrice() { return price; }
    public void setPrice(Product.Price price) { this.price = price; }
}
