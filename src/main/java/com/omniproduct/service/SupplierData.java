package com.omniproduct.service;

import com.omniproduct.model.Product;
import java.util.List;

public record SupplierData(
        String name,
        String contactEmail,
        String contactPhone,
        String country,
        String region,
        List<Product> products) {
}
