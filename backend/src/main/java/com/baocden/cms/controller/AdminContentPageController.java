package com.baocden.cms.controller;

import com.baocden.cms.dto.ContentPageDtos.ContentPageDetailDto;
import com.baocden.cms.dto.ContentPageDtos.ContentPageUpsertRequest;
import com.baocden.cms.service.ContentPageService;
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
@RequestMapping("/api/admin/pages")
@PreAuthorize("hasAuthority('PERM_PAGES') or hasAuthority('PERM_CONTENT_PAGE_ORDER')")
public class AdminContentPageController {

    private final ContentPageService service;

    public AdminContentPageController(ContentPageService service) {
        this.service = service;
    }

    @GetMapping
    public List<ContentPageDetailDto> getAll() {
        return service.getAllPages();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ContentPageDetailDto create(@Valid @RequestBody ContentPageUpsertRequest request) {
        return service.createPage(request);
    }

    @PutMapping("/{id}")
    public ContentPageDetailDto update(
            @PathVariable UUID id,
            @Valid @RequestBody ContentPageUpsertRequest request) {
        return service.updatePage(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        service.deletePage(id);
    }
}
