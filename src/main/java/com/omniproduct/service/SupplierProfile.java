package com.omniproduct.service;

public record SupplierProfile(
        String name,
        String contactEmail,
        String contactPhone,
        String country,
        String region) {
}
