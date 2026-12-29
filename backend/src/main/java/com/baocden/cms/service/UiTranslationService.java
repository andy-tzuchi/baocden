package com.baocden.cms.service;

import com.baocden.cms.dto.TranslationDtos.UiTranslationDto;
import com.baocden.cms.dto.TranslationDtos.UiTranslationUpsertRequest;
import com.baocden.cms.entity.UiTranslation;
import com.baocden.cms.exception.BadRequestException;
import com.baocden.cms.exception.ResourceNotFoundException;
import com.baocden.cms.repository.UiTranslationRepository;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UiTranslationService {

    private final UiTranslationRepository repository;

    public UiTranslationService(UiTranslationRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public Map<String, String> getTranslationMap(String lang) {
        Map<String, String> result = new LinkedHashMap<>();
        for (UiTranslation t : repository.findAll()) {
            String value = switch (Objects.requireNonNullElse(lang, "en").toLowerCase()) {
                case "zh", "zh-tw", "zh-hant" -> t.getTraditionalChinese();
                case "zh-cn", "zh-hans" -> t.getSimplifiedChinese();
                default -> t.getEnglish();
            };
            result.put(t.getUiElementName(), value);
        }
        return result;
    }

    @Transactional(readOnly = true)
    public List<UiTranslationDto> getAll() {
        return repository.findAll().stream().map(this::toDto).toList();
    }

    @Transactional
    public UiTranslationDto create(UiTranslationUpsertRequest request) {
        if (repository.existsByUiElementName(request.uiElementName())) {
            throw new BadRequestException("Translation key already exists: " + request.uiElementName());
        }
        UiTranslation entity = new UiTranslation();
        applyRequest(entity, request);
        return toDto(repository.save(entity));
    }

    @Transactional
    public UiTranslationDto update(UUID id, UiTranslationUpsertRequest request) {
        UiTranslation entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Translation not found: " + id));
        applyRequest(entity, request);
        return toDto(repository.save(entity));
    }

    @Transactional
    public void delete(UUID id) {
        UiTranslation entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Translation not found: " + id));
        repository.delete(entity);
    }

    private void applyRequest(UiTranslation entity, UiTranslationUpsertRequest request) {
        entity.setUiElementName(request.uiElementName());
        entity.setEnglish(Objects.requireNonNullElse(request.english(), ""));
        entity.setTraditionalChinese(Objects.requireNonNullElse(request.traditionalChinese(), ""));
        entity.setSimplifiedChinese(Objects.requireNonNullElse(request.simplifiedChinese(), ""));
    }

    private UiTranslationDto toDto(UiTranslation entity) {
        return new UiTranslationDto(
                entity.getUiTranslationId(),
                entity.getUiElementName(),
                entity.getEnglish(),
                entity.getTraditionalChinese(),
                entity.getSimplifiedChinese());
    }
}
