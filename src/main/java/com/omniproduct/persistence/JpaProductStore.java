package com.omniproduct.persistence;

import com.omniproduct.model.Product;
import com.omniproduct.port.ProductStore;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/** Adaptateur JPA du port ProductStore. Les conversions se font dans la transaction, pour charger les collections. */
@Repository
@Transactional
public class JpaProductStore implements ProductStore {

    private final SpringDataProductRepository jpa;

    public JpaProductStore(SpringDataProductRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public List<Product> findAll() {
        return jpa.findAll().stream().map(EntityMapper::toProduct).toList();
    }

    @Override
    public Optional<Product> findById(String id) {
        return jpa.findById(id).map(EntityMapper::toProduct);
    }

    @Override
    public Product save(Product product) {
        return EntityMapper.toProduct(jpa.save(EntityMapper.toProductEntity(product)));
    }

    @Override
    public void deleteById(String id) {
        jpa.deleteById(id);
    }
}
