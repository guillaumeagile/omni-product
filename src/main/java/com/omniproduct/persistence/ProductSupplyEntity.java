package com.omniproduct.persistence;

import jakarta.persistence.*;
import java.util.Map;

@Entity
@Table(name = "product_supply")
public class ProductSupplyEntity {

    @Id
    private String productId;

    private String supplierId;

    @ElementCollection
    @CollectionTable(name = "product_suppliers", joinColumns = @JoinColumn(name = "product_id"))
    @MapKeyColumn(name = "region")
    private Map<String, SupplierInfoEmbeddable> suppliersRegions;

    public ProductSupplyEntity() {}

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public String getSupplierId() { return supplierId; }
    public void setSupplierId(String supplierId) { this.supplierId = supplierId; }

    public Map<String, SupplierInfoEmbeddable> getSuppliersRegions() { return suppliersRegions; }
    public void setSuppliersRegions(Map<String, SupplierInfoEmbeddable> suppliersRegions) { this.suppliersRegions = suppliersRegions; }

    @Embeddable
    public static class SupplierInfoEmbeddable {
        private String name;
        private String siren;
        private String tvaId;

        public SupplierInfoEmbeddable() {}

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getSiren() { return siren; }
        public void setSiren(String siren) { this.siren = siren; }

        public String getTvaId() { return tvaId; }
        public void setTvaId(String tvaId) { this.tvaId = tvaId; }
    }
}
