package com.omniproduct.persistence;

import com.omniproduct.model.Supplier;
import com.omniproduct.port.SupplierStore;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/** Adaptateur JPA du port SupplierStore. */
@Repository
@Transactional
public class JpaSupplierStore implements SupplierStore {

    private final SpringDataSupplierRepository jpa;

    public JpaSupplierStore(SpringDataSupplierRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public List<Supplier> findAll() {
        return jpa.findAll().stream().map(EntityMapper::toSupplier).toList();
    }

    @Override
    public Optional<Supplier> findById(String id) {
        return jpa.findById(id).map(EntityMapper::toSupplier);
    }

    @Override
    public List<Supplier> findByCountry(String country) {
        return jpa.findByCountry(country).stream().map(EntityMapper::toSupplier).toList();
    }

    @Override
    public List<Supplier> findByRegion(String region) {
        return jpa.findByRegion(region).stream().map(EntityMapper::toSupplier).toList();
    }

    @Override
    public Supplier save(Supplier supplier) {
        return EntityMapper.toSupplier(jpa.save(EntityMapper.toSupplierEntity(supplier)));
    }

    @Override
    public void delete(Supplier supplier) {
        jpa.deleteById(supplier.getId());
    }
}
