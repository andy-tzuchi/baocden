package com.baocden.cms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

public final class PhotoDtos {
    private PhotoDtos() {}

    public record PhotoCategoryDto(
            UUID photoCategoryId,
            String name,
            String nameZh,
            String nameZhHans,
            String descriptionEn,
            String descriptionZh,
            String descriptionZhHans,
            int sortOrder) {}

    public record PhotoCategoryUpsertRequest(
            @NotBlank String name,
            String nameZh,
            String nameZhHans,
            String descriptionEn,
            String descriptionZh,
            String descriptionZhHans,
            int sortOrder) {}

    public record PhotoGalleryItemDto(
            UUID id,
            String title,
            String description,
            String imageFileName,
            boolean excludeFromGallery,
            LocalDate photoDate,
            UUID photoCategoryId,
            Instant createdAt) {}

    public record PhotoGalleryItemUpsertRequest(
            @NotBlank @Size(max = 100) String title,
            @Size(max = 500) String description,
            @NotBlank @Size(max = 500) String imageFileName,
            boolean excludeFromGallery,
            LocalDate photoDate,
            UUID photoCategoryId) {}
}
