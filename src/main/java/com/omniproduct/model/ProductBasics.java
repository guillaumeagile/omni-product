package com.omniproduct.model;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Column;

@Embeddable
public class ProductBasics {
    private String name;
    @Column(name = "slug", unique = true, nullable = false)
    private String slug;

    public ProductBasics() {}

    public ProductBasics(String name, String slug) {
        this.name = name;
        this.slug = slug;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSlug() { return slug; }
    public void setSlug(String slug) { this.slug = slug; }
}
