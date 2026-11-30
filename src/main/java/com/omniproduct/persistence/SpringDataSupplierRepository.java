package com.omniproduct.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SpringDataSupplierRepository extends JpaRepository<SupplierEntity, String> {
    List<SupplierEntity> findByCountry(String country);
    List<SupplierEntity> findByRegion(String region);
}
