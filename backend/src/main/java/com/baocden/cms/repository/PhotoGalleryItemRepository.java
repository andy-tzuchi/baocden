package com.baocden.cms.repository;

import com.baocden.cms.entity.PhotoGalleryItem;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PhotoGalleryItemRepository extends JpaRepository<PhotoGalleryItem, UUID> {
    List<PhotoGalleryItem> findByExcludeFromGalleryFalseOrderByCreatedAtDesc();
    List<PhotoGalleryItem> findByPhotoCategoryPhotoCategoryIdAndExcludeFromGalleryFalseOrderByCreatedAtDesc(UUID categoryId);
    List<PhotoGalleryItem> findAllByOrderByCreatedAtDesc();
}
