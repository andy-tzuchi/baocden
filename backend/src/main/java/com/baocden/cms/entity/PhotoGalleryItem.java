package com.baocden.cms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "photo_gallery_items")
public class PhotoGalleryItem extends BaseAuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "title", nullable = false, length = 100)
    private String title;

    @Column(name = "description", nullable = false, length = 500)
    private String description = "";

    @Column(name = "image_file_name", nullable = false, length = 500)
    private String imageFileName;

    @Column(name = "exclude_from_gallery", nullable = false)
    private boolean excludeFromGallery;

    @Column(name = "photo_date")
    private LocalDate photoDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "photo_category_id")
    private PhotoCategory photoCategory;

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getImageFileName() { return imageFileName; }
    public void setImageFileName(String imageFileName) { this.imageFileName = imageFileName; }
    public boolean isExcludeFromGallery() { return excludeFromGallery; }
    public void setExcludeFromGallery(boolean excludeFromGallery) { this.excludeFromGallery = excludeFromGallery; }
    public LocalDate getPhotoDate() { return photoDate; }
    public void setPhotoDate(LocalDate photoDate) { this.photoDate = photoDate; }
    public PhotoCategory getPhotoCategory() { return photoCategory; }
    public void setPhotoCategory(PhotoCategory photoCategory) { this.photoCategory = photoCategory; }
}
