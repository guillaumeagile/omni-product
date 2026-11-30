package com.omniproduct.service;

import com.omniproduct.model.Product;
import com.omniproduct.model.ProductCatalog;
import com.omniproduct.model.ProductInventory;
import com.omniproduct.model.ProductLogistics;
import com.omniproduct.model.ProductOperations;

import java.util.List;
import java.util.Map;

public interface ProductProperties {
    ProductCatalog catalog();
    ProductOperations operations();

    default String getName() { return catalog().basics().getName(); }
    default void setName(String name) { catalog().basics().setName(name); }
    default String getSlug() { return ((Product) this).getSlug(); }
    default void setSlug(String slug) {
        ((Product) this).setSlug(slug);
        catalog().basics().setSlug(slug);
    }
    default Product.Price getPrice() { return catalog().basics().getPrice(); }
    default void setPrice(Product.Price price) { catalog().basics().setPrice(price); }
    default List<String> getDiscounts() { return catalog().collections().getDiscounts(); }
    default void setDiscounts(List<String> discounts) { catalog().collections().setDiscounts(discounts); }
    default Map<String, String> getImages() { return catalog().collections().getImages(); }
    default void setImages(Map<String, String> images) { catalog().collections().setImages(images); }
    default Map<String, Product.Supplier> getSuppliersRegions() {
        return catalog().collections().getSuppliersRegions();
    }
    default void setSuppliersRegions(Map<String, Product.Supplier> suppliersRegions) {
        catalog().collections().setSuppliersRegions(suppliersRegions);
    }
    default Double getKilos() { return operations().logistics().getKilos(); }
    default void setKilos(Double kilos) { operations().logistics().setKilos(kilos); }
    default String getVolume() { return operations().logistics().getVolume(); }
    default void setVolume(String volume) { operations().logistics().setVolume(volume); }
    default Integer getQuantity() { return operations().inventory().getQuantity(); }
    default void setQuantity(Integer quantity) { operations().inventory().setQuantity(quantity); }
    default Integer getStock() { return operations().inventory().getStock(); }
    default void setStock(Integer stock) { operations().inventory().setStock(stock); }
    default Product.Warehouse getWarehouse() { return operations().logistics().getWarehouse(); }
    default void setWarehouse(Product.Warehouse warehouse) { operations().logistics().setWarehouse(warehouse); }
    default com.omniproduct.model.Supplier getSupplier() { return ((Product) this).supplier(); }
    default void setSupplier(com.omniproduct.model.Supplier supplier) { ((Product) this).setSupplier(supplier); }
}
