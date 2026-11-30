package com.omniproduct.model;

interface SupplierProfileApi {
    default String getName() { return ((Supplier) this).data().name(); }
    default void setName(String value) {
        Supplier supplier = (Supplier) this;
        var data = supplier.data();
        supplier.setData(new com.omniproduct.service.SupplierProfile(
                value, data.contactEmail(), data.contactPhone(), data.country(), data.region()));
    }
    default String getContactEmail() { return ((Supplier) this).data().contactEmail(); }
    default void setContactEmail(String value) {
        Supplier supplier = (Supplier) this;
        var data = supplier.data();
        supplier.setData(new com.omniproduct.service.SupplierProfile(
                data.name(), value, data.contactPhone(), data.country(), data.region()));
    }
    default String getContactPhone() { return ((Supplier) this).data().contactPhone(); }
    default void setContactPhone(String value) {
        Supplier supplier = (Supplier) this;
        var data = supplier.data();
        supplier.setData(new com.omniproduct.service.SupplierProfile(
                data.name(), data.contactEmail(), value, data.country(), data.region()));
    }
    default String getCountry() { return ((Supplier) this).data().country(); }
    default void setCountry(String value) {
        Supplier supplier = (Supplier) this;
        var data = supplier.data();
        supplier.setData(new com.omniproduct.service.SupplierProfile(
                data.name(), data.contactEmail(), data.contactPhone(), value, data.region()));
    }
    default String getRegion() { return ((Supplier) this).data().region(); }
    default void setRegion(String value) {
        Supplier supplier = (Supplier) this;
        var data = supplier.data();
        supplier.setData(new com.omniproduct.service.SupplierProfile(
                data.name(), data.contactEmail(), data.contactPhone(), data.country(), value));
    }
}
