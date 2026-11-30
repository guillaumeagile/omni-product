package com.omniproduct.service;

import com.omniproduct.model.ContactInfo;
import com.omniproduct.model.Supplier;
import com.omniproduct.port.ProductStore;
import com.omniproduct.port.ProductSupplyStore;
import com.omniproduct.port.SupplierStore;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class SupplierService {
    private final SupplierStore supplierStore;
    private final ProductStore productStore;
    private final ProductSupplyStore productSupplyStore;

    public SupplierService(SupplierStore supplierStore, ProductStore productStore,
                           ProductSupplyStore productSupplyStore) {
        this.supplierStore = supplierStore;
        this.productStore = productStore;
        this.productSupplyStore = productSupplyStore;
    }

    public Supplier createSupplier(String id, String name, String contactEmail, String contactPhone,
                                   String country, String region) {
        Supplier supplier = new Supplier(id, name, contactEmail, contactPhone, country, region);
        return supplierStore.save(supplier);
    }

    public Optional<Supplier> getSupplier(String id) {
        return supplierStore.findById(id);
    }

    public List<Supplier> getAllSuppliers() {
        return supplierStore.findAll();
    }

    @Transactional(readOnly = true)
    public List<Supplier> getSuppliersByProduct(String productId) {
        productStore.findById(productId)
            .orElseThrow(() -> new IllegalArgumentException("Product not found: " + productId));
        return productSupplyStore.findByProductId(productId)
            .flatMap(supply -> supplierStore.findById(supply.getSupplierId()))
            .stream()
            .toList();
    }

    public List<Supplier> getSuppliersByCountry(String country) {
        return supplierStore.findByCountry(country);
    }

    public List<Supplier> getSuppliersByRegion(String region) {
        return supplierStore.findByRegion(region);
    }

    public Supplier updateSupplier(String id, String name, String contactEmail, String contactPhone,
                                   String country, String region) {
        Supplier supplier = supplierStore.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Supplier not found: " + id));

        supplier.setName(name);
        supplier.setContact(new ContactInfo(contactEmail, contactPhone));
        supplier.setCountry(country);
        supplier.setRegion(region);

        return supplierStore.save(supplier);
    }

    public void deleteSupplier(String id) {
        Supplier supplier = supplierStore.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Supplier not found: " + id));
        supplierStore.delete(supplier);
    }
}
