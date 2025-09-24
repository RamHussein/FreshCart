package com.FreshCart.FreshCart.entity;

import jakarta.persistence.*;

@Table(name = "brand")
@Entity
public class Brand {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id ;

    @Column(name = "name", nullable = false, unique = true)
    private String name ;

    @Column(name = "slug", nullable = false)
    private String slug ;

    @Column(name = "image", nullable = false)
    private String image ;

    public Brand() {
    }

    public Brand(String name, String image, String slug) {
        this.name = name;
        this.image = image;
        this.slug = slug;
    }

    public long getId() {
        return id;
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

    public String getName() {
        return name;
    }
}
