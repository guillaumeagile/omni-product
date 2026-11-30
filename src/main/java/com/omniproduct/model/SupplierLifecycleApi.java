package com.omniproduct.model;

import java.util.List;

interface SupplierLifecycleApi {
    default List<Product> getProducts() { return ((Supplier) this).lifecycle().products(); }
    default void setProducts(List<Product> values) {
        ((Supplier) this).setLifecycle(new com.omniproduct.service.SupplierProducts(values));
    }
}
