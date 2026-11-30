package com.omniproduct.port;

import com.omniproduct.model.Supplier;

import java.util.List;
import java.util.Optional;

/** Port : persistance des fournisseurs, défini par le cœur applicatif. */
public interface SupplierStore {
    List<Supplier> findAll();
    Optional<Supplier> findById(String id);
    List<Supplier> findByCountry(String country);
    List<Supplier> findByRegion(String region);
    Supplier save(Supplier supplier);
    void delete(Supplier supplier);
}
