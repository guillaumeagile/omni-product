package com.omniproduct.model;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;

import java.util.List;
import java.util.Map;

@Embeddable
public class ProductCatalog {
    @Embedded
    private ProductBasics basics = new ProductBasics();
    @Embedded
    private ProductCollections collections = new ProductCollections();

    public ProductCatalog() {}

    public ProductCatalog(String name, String slug, Product.Price price, List<String> discounts,
                          Map<String, String> images, Map<String, Product.Supplier> suppliersRegions) {
        this.basics = new ProductBasics(name, slug, price);
        this.collections = new ProductCollections(discounts, images, suppliersRegions);
    }

    public ProductBasics basics() { return basics; }
    public ProductCollections collections() { return collections; }
}
