package com.trustcart.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String name;

    @Column(length = 1000)
    private String description;

    @Enumerated(EnumType.STRING)
    private ProductCategory category;

    @DecimalMin("1.00")
    private BigDecimal price;

    @Min(0)
    private int stock;

    private boolean ecoFriendly;

    private String sustainabilityTag;

    private int trustScore;

    @Column(length = 1000)
    private String reviewSummary;

    private String imageUrl;

    @Enumerated(EnumType.STRING)
    private ProductStatus status = ProductStatus.PENDING;

    private LocalDateTime createdAt = LocalDateTime.now();

    @ManyToOne(optional = false)
    private Seller seller;

    public Product() {
    }

    public Product(String name, String description, ProductCategory category, BigDecimal price, int stock,
                   boolean ecoFriendly, String sustainabilityTag, int trustScore, String reviewSummary,
                   String imageUrl, ProductStatus status, Seller seller) {
        this.name = name;
        this.description = description;
        this.category = category;
        this.price = price;
        this.stock = stock;
        this.ecoFriendly = ecoFriendly;
        this.sustainabilityTag = sustainabilityTag;
        this.trustScore = trustScore;
        this.reviewSummary = reviewSummary;
        this.imageUrl = imageUrl;
        this.status = status;
        this.seller = seller;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public ProductCategory getCategory() { return category; }
    public void setCategory(ProductCategory category) { this.category = category; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    public boolean isEcoFriendly() { return ecoFriendly; }
    public void setEcoFriendly(boolean ecoFriendly) { this.ecoFriendly = ecoFriendly; }
    public String getSustainabilityTag() { return sustainabilityTag; }
    public void setSustainabilityTag(String sustainabilityTag) { this.sustainabilityTag = sustainabilityTag; }
    public int getTrustScore() { return trustScore; }
    public void setTrustScore(int trustScore) { this.trustScore = trustScore; }
    public String getReviewSummary() { return reviewSummary; }
    public void setReviewSummary(String reviewSummary) { this.reviewSummary = reviewSummary; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public ProductStatus getStatus() { return status; }
    public void setStatus(ProductStatus status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public Seller getSeller() { return seller; }
    public void setSeller(Seller seller) { this.seller = seller; }
}
