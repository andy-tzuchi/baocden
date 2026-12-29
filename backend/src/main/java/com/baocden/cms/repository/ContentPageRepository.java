package com.baocden.cms.repository;

import com.baocden.cms.entity.ContentPage;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContentPageRepository extends JpaRepository<ContentPage, UUID> {
    List<ContentPage> findByParentIsNullAndExcludeFromMenuFalseOrderBySortOrderAsc();
    List<ContentPage> findAllByOrderBySortOrderAsc();
    Optional<ContentPage> findFirstByNameIgnoreCase(String name);
}
