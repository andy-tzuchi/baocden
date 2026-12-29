package com.baocden.cms.dto;

import jakarta.validation.constraints.NotBlank;
import java.util.UUID;

public final class TranslationDtos {
    private TranslationDtos() {}

    public record UiTranslationDto(
            UUID uiTranslationId,
            String uiElementName,
            String english,
            String traditionalChinese,
            String simplifiedChinese) {}

    public record UiTranslationUpsertRequest(
            @NotBlank String uiElementName,
            String english,
            String traditionalChinese,
            String simplifiedChinese) {}
}
