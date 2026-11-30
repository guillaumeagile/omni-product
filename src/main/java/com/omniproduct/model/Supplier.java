package com.omniproduct.model;

import com.omniproduct.service.SupplierProfile;
import com.omniproduct.service.SupplierProducts;
import com.omniproduct.service.ProductService;
import com.omniproduct.service.SupplierService;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "suppliers")
public class Supplier implements SupplierProfileApi, SupplierLifecycleApi {
    @Id
    private String id;
    private String name;
    private String contactEmail;
    private String contactPhone;
    private String country;
    private String region;
    @Transient
    private SupplierProfile data;
    @Transient
    private SupplierProducts lifecycle;

    @OneToMany(mappedBy = "supplier", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Product> products;

    public Supplier() {}

    public Supplier(String id, String name, String contactEmail, String contactPhone,
                    String country, String region) {
        this.id = id;
        this.name = name;
        this.contactEmail = contactEmail;
        this.contactPhone = contactPhone;
        this.country = country;
        this.region = region;
        this.data = new SupplierProfile(name, contactEmail, contactPhone, country, region);
    }

    public Supplier(String id, String name, ProductService productService, SupplierService supplierService) {
        this.id = id;
        this.name = name;
        this.products = productService.findAll();
        this.region = supplierService.getSupplier(id).map(Supplier::getRegion).orElse(null);
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    SupplierProfile data() {
        if (data == null) {
            data = new SupplierProfile(name, contactEmail, contactPhone, country, region);
        }
        return data;
    }

    SupplierProducts lifecycle() {
        if (lifecycle == null) lifecycle = new SupplierProducts(products);
        return lifecycle;
    }

    void setData(SupplierProfile data) {
        this.data = data;
        this.name = data.name();
        this.contactEmail = data.contactEmail();
        this.contactPhone = data.contactPhone();
        this.country = data.country();
        this.region = data.region();
    }

    void setLifecycle(SupplierProducts lifecycle) {
        this.lifecycle = lifecycle;
        this.products = lifecycle.products();
    }
}
