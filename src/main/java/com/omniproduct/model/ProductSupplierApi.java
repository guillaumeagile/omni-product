package com.omniproduct.model;

import java.util.Map;

interface ProductSupplierApi {
    default Map<String, Product.Supplier> getSuppliersRegions() {
        return ((Product) this).getData().getData4().getValues();
    }
    default void setSuppliersRegions(Map<String, Product.Supplier> values) {
        ((Product) this).getData().getData4().setValues(values);
    }
    default Supplier getSupplier() { return ((Product) this).getData3(); }
    default void setSupplier(Supplier value) { ((Product) this).setData3(value); }
}
