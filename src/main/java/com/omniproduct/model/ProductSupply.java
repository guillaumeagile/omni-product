package com.omniproduct.model;

import java.util.Map;

/** Contexte Supplier côté produit : référence le fournisseur par son identifiant. */
public class ProductSupply {

    private String productId;
    private String supplierId;
    private Map<String, Product.Supplier> suppliersRegions;

    public ProductSupply() {}

    public ProductSupply(String productId, String supplierId, Map<String, Product.Supplier> suppliersRegions) {
        this.productId = productId;
        this.supplierId = supplierId;
        this.suppliersRegions = suppliersRegions;
    }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public String getSupplierId() { return supplierId; }
    public void setSupplierId(String supplierId) { this.supplierId = supplierId; }

    public Map<String, Product.Supplier> getSuppliersRegions() { return suppliersRegions; }
    public void setSuppliersRegions(Map<String, Product.Supplier> suppliersRegions) { this.suppliersRegions = suppliersRegions; }
}
