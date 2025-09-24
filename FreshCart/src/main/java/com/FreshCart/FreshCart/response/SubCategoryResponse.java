package com.FreshCart.FreshCart.response;

public class SubCategoryResponse {

    private long id ;
    private String name ;
    private String slug ;
    private String categoryName ;

    public SubCategoryResponse(long id, String name, String slug, String categoryName) {
        this.id = id;
        this.name = name;
        this.slug = slug;
        this.categoryName = categoryName;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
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

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }
}
