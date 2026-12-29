package com.baocden.cms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "photo_categories")
public class PhotoCategory extends BaseAuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "photo_category_id", nullable = false, updatable = false)
    private UUID photoCategoryId;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "name_zh", nullable = false)
    private String nameZh = "";

    @Column(name = "name_zh_hans", nullable = false)
    private String nameZhHans = "";

    @Column(name = "description_en", nullable = false, columnDefinition = "TEXT")
    private String descriptionEn = "";

    @Column(name = "description_zh", nullable = false, columnDefinition = "TEXT")
    private String descriptionZh = "";

    @Column(name = "description_zh_hans", nullable = false, columnDefinition = "TEXT")
    private String descriptionZhHans = "";

    @Column(name = "sort_order", nullable = false)
    private int sortOrder;

    @OneToMany(mappedBy = "photoCategory", fetch = FetchType.LAZY)
    private List<PhotoGalleryItem> photos = new ArrayList<>();

    public UUID getPhotoCategoryId() { return photoCategoryId; }
    public void setPhotoCategoryId(UUID photoCategoryId) { this.photoCategoryId = photoCategoryId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getNameZh() { return nameZh; }
    public void setNameZh(String nameZh) { this.nameZh = nameZh; }
    public String getNameZhHans() { return nameZhHans; }
    public void setNameZhHans(String nameZhHans) { this.nameZhHans = nameZhHans; }
    public String getDescriptionEn() { return descriptionEn; }
    public void setDescriptionEn(String descriptionEn) { this.descriptionEn = descriptionEn; }
    public String getDescriptionZh() { return descriptionZh; }
    public void setDescriptionZh(String descriptionZh) { this.descriptionZh = descriptionZh; }
    public String getDescriptionZhHans() { return descriptionZhHans; }
    public void setDescriptionZhHans(String descriptionZhHans) { this.descriptionZhHans = descriptionZhHans; }
    public int getSortOrder() { return sortOrder; }
    public void setSortOrder(int sortOrder) { this.sortOrder = sortOrder; }
    public List<PhotoGalleryItem> getPhotos() { return photos; }
    public void setPhotos(List<PhotoGalleryItem> photos) { this.photos = photos; }
}
