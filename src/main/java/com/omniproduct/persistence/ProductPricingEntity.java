package com.omniproduct.persistence;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "product_pricing")
public class ProductPricingEntity {

    @Id
    private String productId;

    @Embedded
    private PriceEmbeddable price;

    @ElementCollection
    @CollectionTable(name = "product_discounts", joinColumns = @JoinColumn(name = "product_id"))
    @Column(name = "discount")
    private List<String> discounts;

    public ProductPricingEntity() {}

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public PriceEmbeddable getPrice() { return price; }
    public void setPrice(PriceEmbeddable price) { this.price = price; }

    public List<String> getDiscounts() { return discounts; }
    public void setDiscounts(List<String> discounts) { this.discounts = discounts; }

    @Embeddable
    public static class PriceEmbeddable {
        private Double base;
        private Double tax;
        private Double taxRate;

        public PriceEmbeddable() {}

        public Double getBase() { return base; }
        public void setBase(Double base) { this.base = base; }

        public Double getTax() { return tax; }
        public void setTax(Double tax) { this.tax = tax; }

        public Double getTaxRate() { return taxRate; }
        public void setTaxRate(Double taxRate) { this.taxRate = taxRate; }
    }
}
