package com.omniproduct.model;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.MapKeyColumn;
import jakarta.persistence.JoinColumn;

import java.util.List;
import java.util.Map;

@Embeddable
public class ProductCollections {
    @ElementCollection
    @CollectionTable(name = "product_discounts", joinColumns = @JoinColumn(name = "product_id"))
    @Column(name = "discount")
    private List<String> discounts;
    @ElementCollection
    @CollectionTable(name = "product_images", joinColumns = @JoinColumn(name = "product_id"))
    @MapKeyColumn(name = "image_key")
    @Column(name = "image_detail")
    private Map<String, String> images;
    @ElementCollection
    @CollectionTable(name = "product_suppliers", joinColumns = @JoinColumn(name = "product_id"))
    @MapKeyColumn(name = "region")
    private Map<String, Product.Supplier> suppliersRegions;

    public ProductCollections() {}

    public ProductCollections(List<String> discounts, Map<String, String> images,
                              Map<String, Product.Supplier> suppliersRegions) {
        this.discounts = discounts;
        this.images = images;
        this.suppliersRegions = suppliersRegions;
    }

    public List<String> getDiscounts() { return discounts; }
    public void setDiscounts(List<String> discounts) { this.discounts = discounts; }
    public Map<String, String> getImages() { return images; }
    public void setImages(Map<String, String> images) { this.images = images; }
    public Map<String, Product.Supplier> getSuppliersRegions() { return suppliersRegions; }
    public void setSuppliersRegions(Map<String, Product.Supplier> suppliersRegions) {
        this.suppliersRegions = suppliersRegions;
    }
}
