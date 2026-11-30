package com.omniproduct.port;

import com.omniproduct.model.Product;

import java.util.List;
import java.util.Optional;

/** Port : persistance des produits, défini par le cœur applicatif. */
public interface ProductStore {
    List<Product> findAll();
    Optional<Product> findById(String id);
    Product save(Product product);
    void deleteById(String id);
}
