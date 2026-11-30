package com.omniproduct.model;

import jakarta.persistence.Embeddable;

/** Coordonnées d'un fournisseur. */
@Embeddable
public class ContactInfo {

    private String contactEmail;
    private String contactPhone;

    public ContactInfo() {}

    public ContactInfo(String contactEmail, String contactPhone) {
        this.contactEmail = contactEmail;
        this.contactPhone = contactPhone;
    }

    public String getContactEmail() { return contactEmail; }
    public void setContactEmail(String contactEmail) { this.contactEmail = contactEmail; }

    public String getContactPhone() { return contactPhone; }
    public void setContactPhone(String contactPhone) { this.contactPhone = contactPhone; }
}
