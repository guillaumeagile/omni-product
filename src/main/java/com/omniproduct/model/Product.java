package com.omniproduct.model;

import jakarta.persistence.*;
import com.omniproduct.service.ProductProperties;
import java.util.List;
import java.util.Map;

@Entity
@Table(name = "products")
public class Product implements ProductProperties {
    @Id
    private String id;

    @Column(unique = true, nullable = false)
    private String slug;

    @Embedded
    private ProductCatalog catalog = new ProductCatalog();

    @Embedded
    private ProductOperations operations = new ProductOperations();

    @ManyToOne
    @JoinColumn(name = "supplier_id")
    private com.omniproduct.model.Supplier supplier;

    public Product() {}

    public Product(String id, String name, String slug, Price price, List<String> discounts,
                   Map<String, String> images, Map<String, Supplier> suppliersRegions, Double weight,
                   String dimensions, Integer quantity, Integer stock, Warehouse warehouse) {
        this.id = id;
        this.slug = slug;
        this.catalog = new ProductCatalog(name, slug, price, discounts, images, suppliersRegions);
        this.operations = new ProductOperations(weight, dimensions, warehouse, quantity, stock);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public ProductCatalog catalog() {
        return catalog;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public void setCatalog(ProductCatalog catalog) {
        this.catalog = catalog;
    }

    public ProductOperations operations() {
        return operations;
    }

    public void setOperations(ProductOperations operations) {
        this.operations = operations;
    }

    public com.omniproduct.model.Supplier supplier() {
        return supplier;
    }

    public void setSupplier(com.omniproduct.model.Supplier supplier) {
        this.supplier = supplier;
    }

    @Override
    public String getSlug() {
        return slug;
    }

    @Embeddable
    public static class Supplier {
        private String name;
        private String siren;
        private String tvaId;

        public Supplier() {}

        public Supplier(String name, String siren, String tvaId) {
            this.name = name;
            this.siren = siren;
            this.tvaId = tvaId;
        }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getSiren() { return siren; }
        public void setSiren(String siren) { this.siren = siren; }
        public String getTvaId() { return tvaId; }
        public void setTvaId(String tvaId) { this.tvaId = tvaId; }
    }

    @Embeddable
    public static class Price {
        private Double base;
        private Double tax;
        private Double taxRate;

        public Price() {}

        public Price(Double base, Double tax, Double taxRate) {
            this.base = base;
            this.tax = tax;
            this.taxRate = taxRate;
        }

        public Double getBase() { return base; }
        public void setBase(Double base) { this.base = base; }
        public Double getTax() { return tax; }
        public void setTax(Double tax) { this.tax = tax; }
        public Double getTaxRate() { return taxRate; }
        public void setTaxRate(Double taxRate) { this.taxRate = taxRate; }
    }

    @Embeddable
    public static class Warehouse {
        private String location;

        public Warehouse() {}

        public Warehouse(String location) {
            this.location = location;
        }

        public String getLocation() { return location; }
        public void setLocation(String location) { this.location = location; }
    }
}
