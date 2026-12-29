package com.baocden.cms.controller;

import com.baocden.cms.dto.TranslationDtos.UiTranslationDto;
import com.baocden.cms.dto.TranslationDtos.UiTranslationUpsertRequest;
import com.baocden.cms.service.UiTranslationService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/translations")
@PreAuthorize("hasAuthority('PERM_TRANSLATIONS')")
public class AdminTranslationController {

    private final UiTranslationService service;

    public AdminTranslationController(UiTranslationService service) {
        this.service = service;
    }

    @GetMapping
    public List<UiTranslationDto> getAll() {
        return service.getAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UiTranslationDto create(@Valid @RequestBody UiTranslationUpsertRequest request) {
        return service.create(request);
    }

    @PutMapping("/{id}")
    public UiTranslationDto update(
            @PathVariable UUID id,
            @Valid @RequestBody UiTranslationUpsertRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        service.delete(id);
    }
}
