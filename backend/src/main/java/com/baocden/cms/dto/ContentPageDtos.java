package com.baocden.cms.dto;

import jakarta.validation.constraints.NotBlank;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public final class ContentPageDtos {
    private ContentPageDtos() {}

    public record ContentPageSummaryDto(
            UUID contentPageId,
            String name,
            String nameZh,
            String nameZhHans,
            int sortOrder,
            int pageType,
            boolean excludeFromMenu,
            UUID parentId,
            List<ContentPageSummaryDto> children) {}

    public record ContentPageDetailDto(
            UUID contentPageId,
            String name,
            String nameZh,
            String nameZhHans,
            String contentEn,
            String contentZh,
            String contentZhHans,
            int sortOrder,
            int pageType,
            boolean excludeFromMenu,
            UUID parentId,
            Instant createdAt,
            Instant updatedAt) {}

    public record ContentPageUpsertRequest(
            @NotBlank String name,
            String nameZh,
            String nameZhHans,
            String contentEn,
            String contentZh,
            String contentZhHans,
            boolean excludeFromMenu,
            int sortOrder,
            int pageType,
            UUID parentId) {}
}
