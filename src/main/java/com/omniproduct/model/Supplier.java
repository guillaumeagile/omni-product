package com.omniproduct.model;

import jakarta.persistence.*;

/** Contexte Supplier. Les produits référencent le fournisseur par identifiant (voir ProductSupply). */
@Entity
@Table(name = "suppliers")
public class Supplier {
    @Id
    private String id;

    private String name;

    @Embedded
    private ContactInfo contact;

    private String country;
    private String region;

    public Supplier() {}

    public Supplier(String id, String name, String contactEmail, String contactPhone,
                    String country, String region) {
        this.id = id;
        this.name = name;
        this.contact = new ContactInfo(contactEmail, contactPhone);
        this.country = country;
        this.region = region;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public ContactInfo getContact() { return contact; }
    public void setContact(ContactInfo contact) { this.contact = contact; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
}
