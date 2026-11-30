package com.omniproduct.model;

interface ProductLifecycleApi {
    default Double getKilos() { return ((Product) this).getData2().logistics().getKilos(); }
    default void setKilos(Double value) { ((Product) this).getData2().logistics().setKilos(value); }
    default String getVolume() { return ((Product) this).getData2().logistics().getVolume(); }
    default void setVolume(String value) { ((Product) this).getData2().logistics().setVolume(value); }
    default Integer getQuantity() { return ((Product) this).getData2().storage().getQuantity(); }
    default void setQuantity(Integer value) { ((Product) this).getData2().storage().setQuantity(value); }
    default Integer getStock() { return ((Product) this).getData2().storage().getStock(); }
    default void setStock(Integer value) { ((Product) this).getData2().storage().setStock(value); }
    default Product.Warehouse getWarehouse() { return ((Product) this).getData2().storage().getWarehouse(); }
    default void setWarehouse(Product.Warehouse value) { ((Product) this).getData2().storage().setWarehouse(value); }
}
