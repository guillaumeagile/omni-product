package com.omniproduct.service;

import com.omniproduct.model.Product;
import com.omniproduct.port.ProductStore;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductStore productStore;

    public ProductService(ProductStore productStore) {
        this.productStore = productStore;
    }

    public List<Product> findAll() {
        return productStore.findAll();
    }

    public Optional<Product> findById(String id) {
        return productStore.findById(id);
    }

    public Product save(Product product) {
        return productStore.save(product);
    }

    public void deleteById(String id) {
        productStore.deleteById(id);
    }
}
