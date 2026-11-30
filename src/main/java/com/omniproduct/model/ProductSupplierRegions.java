package com.omniproduct.model;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Embeddable;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.MapKeyColumn;
import jakarta.persistence.JoinColumn;
import java.util.Map;

@Embeddable
public class ProductSupplierRegions {
    @ElementCollection
    @CollectionTable(name = "product_suppliers", joinColumns = @JoinColumn(name = "product_id"))
    @MapKeyColumn(name = "region")
    private Map<String, Product.Supplier> values;

    public ProductSupplierRegions() {}
    public ProductSupplierRegions(Map<String, Product.Supplier> values) { this.values = values; }
    public Map<String, Product.Supplier> getValues() { return values; }
    public void setValues(Map<String, Product.Supplier> values) { this.values = values; }
}
