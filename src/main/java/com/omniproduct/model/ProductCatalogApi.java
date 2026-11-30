package com.omniproduct.model;

import java.util.List;
import java.util.Map;

interface ProductCatalogApi {
    default String getName() { return ((Product) this).getData().getData().getName(); }
    default void setName(String name) { ((Product) this).getData().getData().setName(name); }
    default String getSlug() { return ((Product) this).value(); }
    default void setSlug(String slug) {
        Product product = (Product) this;
        product.accept(slug);
        product.getData().getData().setSlug(slug);
    }
    default Product.Price getPrice() { return ((Product) this).getData().getData3().getPrice(); }
    default void setPrice(Product.Price price) { ((Product) this).getData().getData3().setPrice(price); }
    default List<String> getDiscounts() { return ((Product) this).getData().getData2().getDiscounts(); }
    default void setDiscounts(List<String> values) { ((Product) this).getData().getData2().setDiscounts(values); }
    default Map<String, String> getImages() { return ((Product) this).getData().getData2().getImages(); }
    default void setImages(Map<String, String> values) { ((Product) this).getData().getData2().setImages(values); }
}
