package com.FreshCart.FreshCart.response;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

public class ProductResponse {
    private long id;
    private String title;
    private String description;
    private BigDecimal price;
    private Integer quantity;
    private Integer sold;
    private String imageCover;
    private Date createdAt;
    private Date updatedAt;
    private List<String> images;
    private Double ratingsAverage;
    private Integer ratingsQuantity;

    // Only names instead of full objects
    private String categoryName;
    private String subCategoryName;
    private String brandName;

    public ProductResponse(long id, String title, String description, BigDecimal price, Integer quantity, Integer sold, String imageCover, Date createdAt, Date updatedAt, List<String> images, Integer ratingsQuantity, Double ratingsAverage, String categoryName, String subCategoryName, String brandName) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
        this.sold = sold;
        this.imageCover = imageCover;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.images = images;
        this.ratingsQuantity = ratingsQuantity;
        this.ratingsAverage = ratingsAverage;
        this.categoryName = categoryName;
        this.subCategoryName = subCategoryName;
        this.brandName = brandName;
    }

    public String getBrandName() {
        return brandName;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    public String getSubCategoryName() {
        return subCategoryName;
    }

    public void setSubCategoryName(String subCategoryName) {
        this.subCategoryName = subCategoryName;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public Integer getRatingsQuantity() {
        return ratingsQuantity;
    }

    public void setRatingsQuantity(Integer ratingsQuantity) {
        this.ratingsQuantity = ratingsQuantity;
    }

    public Double getRatingsAverage() {
        return ratingsAverage;
    }

    public void setRatingsAverage(Double ratingsAverage) {
        this.ratingsAverage = ratingsAverage;
    }

    public List<String> getImages() {
        return images;
    }

    public void setImages(List<String> images) {
        this.images = images;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public String getImageCover() {
        return imageCover;
    }

    public void setImageCover(String imageCover) {
        this.imageCover = imageCover;
    }

    public Integer getSold() {
        return sold;
    }

    public void setSold(Integer sold) {
        this.sold = sold;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
