package com.omniproduct.model;

import jakarta.persistence.*;
import java.util.List;

/** Contexte Pricing : prix et remises d'un produit. */
@Entity
@Table(name = "product_pricing")
public class ProductPricing {

    @Id
    private String productId;

    @Embedded
    private Product.Price price;

    @ElementCollection
    @CollectionTable(name = "product_discounts", joinColumns = @JoinColumn(name = "product_id"))
    @Column(name = "discount")
    private List<String> discounts;

    public ProductPricing() {}

    public ProductPricing(String productId, Product.Price price, List<String> discounts) {
        this.productId = productId;
        this.price = price;
        this.discounts = discounts;
    }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public Product.Price getPrice() { return price; }
    public void setPrice(Product.Price price) { this.price = price; }

    public List<String> getDiscounts() { return discounts; }
    public void setDiscounts(List<String> discounts) { this.discounts = discounts; }
}
