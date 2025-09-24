package com.FreshCart.FreshCart.entity;

import jakarta.persistence.*;

@Table(name = "category")
@Entity
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id ;

    @Column(name = "name", nullable = false, unique = true)
    private String name ;

    @Column(name = "slug", nullable = false)
    private String slug ;

    @Column(name = "image", nullable = false)
    private String image ;

    public Category( String name, String slug, String image) {
        this.name = name;
        this.slug = slug;
        this.image = image;
    }

    public Category() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public long getId() {
        return id;
    }
}
