package com.baocden.cms.repository;

import com.baocden.cms.entity.UiTranslation;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UiTranslationRepository extends JpaRepository<UiTranslation, UUID> {
    Optional<UiTranslation> findByUiElementName(String uiElementName);
    boolean existsByUiElementName(String uiElementName);
}
