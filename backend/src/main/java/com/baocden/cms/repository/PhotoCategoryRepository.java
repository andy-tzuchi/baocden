package com.baocden.cms.repository;

import com.baocden.cms.entity.PhotoCategory;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PhotoCategoryRepository extends JpaRepository<PhotoCategory, UUID> {
    List<PhotoCategory> findAllByOrderBySortOrderAsc();
}
