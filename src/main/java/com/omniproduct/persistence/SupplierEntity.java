package com.omniproduct.persistence;

import jakarta.persistence.*;

@Entity
@Table(name = "suppliers")
public class SupplierEntity {

    @Id
    private String id;

    private String name;

    @Embedded
    private ContactEmbeddable contact;

    private String country;
    private String region;

    public SupplierEntity() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public ContactEmbeddable getContact() { return contact; }
    public void setContact(ContactEmbeddable contact) { this.contact = contact; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }

    @Embeddable
    public static class ContactEmbeddable {
        private String contactEmail;
        private String contactPhone;

        public ContactEmbeddable() {}

        public String getContactEmail() { return contactEmail; }
        public void setContactEmail(String contactEmail) { this.contactEmail = contactEmail; }

        public String getContactPhone() { return contactPhone; }
        public void setContactPhone(String contactPhone) { this.contactPhone = contactPhone; }
    }
}
