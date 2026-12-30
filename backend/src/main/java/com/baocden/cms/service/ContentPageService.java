package com.baocden.cms.service;

import com.baocden.cms.dto.ContentPageDtos.ContentPageDetailDto;
import com.baocden.cms.dto.ContentPageDtos.ContentPageSummaryDto;
import com.baocden.cms.dto.ContentPageDtos.ContentPageUpsertRequest;
import com.baocden.cms.entity.ContentPage;
import com.baocden.cms.exception.BadRequestException;
import com.baocden.cms.exception.ResourceNotFoundException;
import com.baocden.cms.repository.ContentPageRepository;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ContentPageService {

    private final ContentPageRepository contentPageRepository;

    public ContentPageService(ContentPageRepository contentPageRepository) {
        this.contentPageRepository = contentPageRepository;
    }

    @Transactional(readOnly = true)
    public List<ContentPageSummaryDto> getPublicMenuTree() {
        return contentPageRepository.findFirstByNameIgnoreCase("home")
                .map(home -> home.getChildren().stream()
                        .filter(c -> !c.isExcludeFromMenu())
                        .map(child -> {
                            // Home is self-parented in seed data; include it as a leaf menu item without recursing
                            if (child.getContentPageId().equals(home.getContentPageId())) {
                                return new ContentPageSummaryDto(
                                        child.getContentPageId(),
                                        child.getName(),
                                        child.getNameZh(),
                                        child.getNameZhHans(),
                                        child.getSortOrder(),
                                        child.getPageType(),
                                        child.isExcludeFromMenu(),
                                        home.getContentPageId(),
                                        List.of());
                            }
                            Set<UUID> visited = new HashSet<>();
                            visited.add(home.getContentPageId());
                            return toSummaryDto(child, visited);
                        })
                        .toList())
                .orElseGet(() -> contentPageRepository.findByParentIsNullAndExcludeFromMenuFalseOrderBySortOrderAsc()
                        .stream()
                        .map(p -> toSummaryDto(p, new HashSet<>()))
                        .toList());
    }

    @Transactional(readOnly = true)
    public ContentPageDetailDto getHomePage() {
        ContentPage home = contentPageRepository.findFirstByNameIgnoreCase("home")
                .orElseGet(() -> contentPageRepository.findAllByOrderBySortOrderAsc().stream()
                        .findFirst()
                        .orElseThrow(() -> new ResourceNotFoundException("No content pages found")));
        return toDetailDto(home);
    }

    @Transactional(readOnly = true)
    public ContentPageDetailDto getPageById(UUID id) {
        return toDetailDto(findOrThrow(id));
    }

    @Transactional(readOnly = true)
    public List<ContentPageDetailDto> getAllPages() {
        return contentPageRepository.findAllByOrderBySortOrderAsc().stream()
                .map(this::toDetailDto)
                .toList();
    }

    @Transactional
    public ContentPageDetailDto createPage(ContentPageUpsertRequest request) {
        ContentPage page = new ContentPage();
        applyRequest(page, request);
        return toDetailDto(contentPageRepository.save(page));
    }

    @Transactional
    public ContentPageDetailDto updatePage(UUID id, ContentPageUpsertRequest request) {
        ContentPage page = findOrThrow(id);
        if (request.parentId() != null && request.parentId().equals(id)) {
            throw new BadRequestException("A page cannot be its own parent");
        }
        applyRequest(page, request);
        return toDetailDto(contentPageRepository.save(page));
    }

    @Transactional
    public void deletePage(UUID id) {
        ContentPage page = findOrThrow(id);
        contentPageRepository.delete(page);
    }

    private ContentPage findOrThrow(UUID id) {
        return contentPageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ContentPage not found: " + id));
    }

    private void applyRequest(ContentPage page, ContentPageUpsertRequest request) {
        page.setName(request.name());
        page.setNameZh(Objects.requireNonNullElse(request.nameZh(), ""));
        page.setNameZhHans(Objects.requireNonNullElse(request.nameZhHans(), ""));
        page.setContentEn(Objects.requireNonNullElse(request.contentEn(), ""));
        page.setContentZh(Objects.requireNonNullElse(request.contentZh(), ""));
        page.setContentZhHans(Objects.requireNonNullElse(request.contentZhHans(), ""));
        page.setExcludeFromMenu(request.excludeFromMenu());
        page.setSortOrder(request.sortOrder());
        page.setPageType(request.pageType());
        if (request.parentId() != null) {
            page.setParent(findOrThrow(request.parentId()));
        } else {
            page.setParent(null);
        }
    }

    private ContentPageSummaryDto toSummaryDto(ContentPage page, Set<UUID> visited) {
        visited.add(page.getContentPageId());
        List<ContentPageSummaryDto> children = page.getChildren().stream()
                .filter(c -> !c.isExcludeFromMenu() && !visited.contains(c.getContentPageId()))
                .map(c -> toSummaryDto(c, new HashSet<>(visited)))
                .toList();
        return new ContentPageSummaryDto(
                page.getContentPageId(),
                page.getName(),
                page.getNameZh(),
                page.getNameZhHans(),
                page.getSortOrder(),
                page.getPageType(),
                page.isExcludeFromMenu(),
                page.getParent() != null ? page.getParent().getContentPageId() : null,
                children);
    }

    private ContentPageDetailDto toDetailDto(ContentPage page) {
        return new ContentPageDetailDto(
                page.getContentPageId(),
                page.getName(),
                page.getNameZh(),
                page.getNameZhHans(),
                page.getContentEn(),
                page.getContentZh(),
                page.getContentZhHans(),
                page.getSortOrder(),
                page.getPageType(),
                page.isExcludeFromMenu(),
                page.getParent() != null ? page.getParent().getContentPageId() : null,
                page.getCreatedAt(),
                page.getUpdatedAt());
    }
}
