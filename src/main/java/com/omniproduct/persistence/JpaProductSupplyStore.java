package com.omniproduct.persistence;

import com.omniproduct.model.ProductSupply;
import com.omniproduct.port.ProductSupplyStore;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/** Adaptateur JPA du port ProductSupplyStore. */
@Repository
@Transactional
public class JpaProductSupplyStore implements ProductSupplyStore {

    private final SpringDataProductSupplyRepository jpa;

    public JpaProductSupplyStore(SpringDataProductSupplyRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Optional<ProductSupply> findByProductId(String productId) {
        return jpa.findById(productId).map(EntityMapper::toProductSupply);
    }

    @Override
    public ProductSupply save(ProductSupply productSupply) {
        return EntityMapper.toProductSupply(jpa.save(EntityMapper.toProductSupplyEntity(productSupply)));
    }
}
