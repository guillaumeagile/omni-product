package com.omniproduct.model;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import jakarta.persistence.Column;

@Embeddable
public class ProductBasics {
    private String name;
    @Column(name = "catalog_slug")
    private String slug;
    @Embedded
    private Product.Price price;

    public ProductBasics() {}

    public ProductBasics(String name, String slug, Product.Price price) {
        this.name = name;
        this.slug = slug;
        this.price = price;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSlug() { return slug; }
    public void setSlug(String slug) { this.slug = slug; }
    public Product.Price getPrice() { return price; }
    public void setPrice(Product.Price price) { this.price = price; }
}
