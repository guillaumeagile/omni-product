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
    private ProductPricing pricing = new ProductPricing();
    @Embedded
    private ProductCollections collections = new ProductCollections();
    @Embedded
    private ProductSupplierRegions extra = new ProductSupplierRegions();

    public ProductCatalog() {}

    public ProductCatalog(String name, String slug, Product.Price price, List<String> discounts,
                          Map<String, String> images, Map<String, Product.Supplier> suppliersRegions) {
        this.basics = new ProductBasics(name, slug);
        this.pricing = new ProductPricing(price);
        this.collections = new ProductCollections(discounts, images);
        this.extra = new ProductSupplierRegions(suppliersRegions);
    }

    public ProductBasics getData(Object... ignored) { return basics; }
    public ProductCollections getData2(Object... ignored) { return collections; }
    public ProductPricing getData3(Object... ignored) { return pricing; }
    public ProductSupplierRegions getData4(Object... ignored) { return extra; }
}
