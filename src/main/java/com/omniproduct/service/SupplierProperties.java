package com.omniproduct.service;

import com.omniproduct.model.Product;
import com.omniproduct.model.Supplier;
import java.util.List;

public interface SupplierProperties {
    default String getName() { return ((Supplier) this).data().name(); }
    default void setName(String name) {
        Supplier supplier = (Supplier) this;
        SupplierData data = supplier.data();
        supplier.setData(new SupplierData(name, data.contactEmail(), data.contactPhone(),
                data.country(), data.region(), data.products()));
    }
    default String getContactEmail() { return ((Supplier) this).data().contactEmail(); }
    default void setContactEmail(String value) {
        Supplier supplier = (Supplier) this;
        SupplierData data = supplier.data();
        supplier.setData(new SupplierData(data.name(), value, data.contactPhone(),
                data.country(), data.region(), data.products()));
    }
    default String getContactPhone() { return ((Supplier) this).data().contactPhone(); }
    default void setContactPhone(String value) {
        Supplier supplier = (Supplier) this;
        SupplierData data = supplier.data();
        supplier.setData(new SupplierData(data.name(), data.contactEmail(), value,
                data.country(), data.region(), data.products()));
    }
    default String getCountry() { return ((Supplier) this).data().country(); }
    default void setCountry(String value) {
        Supplier supplier = (Supplier) this;
        SupplierData data = supplier.data();
        supplier.setData(new SupplierData(data.name(), data.contactEmail(), data.contactPhone(),
                value, data.region(), data.products()));
    }
    default String getRegion() { return ((Supplier) this).data().region(); }
    default void setRegion(String value) {
        Supplier supplier = (Supplier) this;
        SupplierData data = supplier.data();
        supplier.setData(new SupplierData(data.name(), data.contactEmail(), data.contactPhone(),
                data.country(), value, data.products()));
    }
    default List<Product> getProducts() { return ((Supplier) this).data().products(); }
    default void setProducts(List<Product> products) {
        Supplier supplier = (Supplier) this;
        SupplierData data = supplier.data();
        supplier.setData(new SupplierData(data.name(), data.contactEmail(), data.contactPhone(),
                data.country(), data.region(), products));
    }
}
