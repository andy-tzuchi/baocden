package com.baocden.cms.service;

import com.baocden.cms.dto.PhotoDtos.PhotoCategoryDto;
import com.baocden.cms.dto.PhotoDtos.PhotoCategoryUpsertRequest;
import com.baocden.cms.dto.PhotoDtos.PhotoGalleryItemDto;
import com.baocden.cms.dto.PhotoDtos.PhotoGalleryItemUpsertRequest;
import com.baocden.cms.entity.PhotoCategory;
import com.baocden.cms.entity.PhotoGalleryItem;
import com.baocden.cms.exception.ResourceNotFoundException;
import com.baocden.cms.repository.PhotoCategoryRepository;
import com.baocden.cms.repository.PhotoGalleryItemRepository;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PhotoGalleryService {

    private final PhotoCategoryRepository categoryRepository;
    private final PhotoGalleryItemRepository itemRepository;

    public PhotoGalleryService(
            PhotoCategoryRepository categoryRepository,
            PhotoGalleryItemRepository itemRepository) {
        this.categoryRepository = categoryRepository;
        this.itemRepository = itemRepository;
    }

    @Transactional(readOnly = true)
    public List<PhotoCategoryDto> getAllCategories() {
        return categoryRepository.findAllByOrderBySortOrderAsc()
                .stream().map(this::toCategoryDto).toList();
    }

    @Transactional(readOnly = true)
    public List<PhotoGalleryItemDto> getPublicPhotos(UUID categoryId) {
        List<PhotoGalleryItem> items = categoryId != null
                ? itemRepository.findByPhotoCategoryPhotoCategoryIdAndExcludeFromGalleryFalseOrderByCreatedAtDesc(categoryId)
                : itemRepository.findByExcludeFromGalleryFalseOrderByCreatedAtDesc();
        return items.stream().map(this::toItemDto).toList();
    }

    @Transactional(readOnly = true)
    public List<PhotoGalleryItemDto> getAllPhotos() {
        return itemRepository.findAllByOrderByCreatedAtDesc()
                .stream().map(this::toItemDto).toList();
    }

    @Transactional
    public PhotoCategoryDto createCategory(PhotoCategoryUpsertRequest request) {
        PhotoCategory category = new PhotoCategory();
        applyCategory(category, request);
        return toCategoryDto(categoryRepository.save(category));
    }

    @Transactional
    public PhotoCategoryDto updateCategory(UUID id, PhotoCategoryUpsertRequest request) {
        PhotoCategory category = findCategoryOrThrow(id);
        applyCategory(category, request);
        return toCategoryDto(categoryRepository.save(category));
    }

    @Transactional
    public void deleteCategory(UUID id) {
        categoryRepository.delete(findCategoryOrThrow(id));
    }

    @Transactional
    public PhotoGalleryItemDto createPhoto(PhotoGalleryItemUpsertRequest request) {
        PhotoGalleryItem item = new PhotoGalleryItem();
        applyItem(item, request);
        return toItemDto(itemRepository.save(item));
    }

    @Transactional
    public PhotoGalleryItemDto updatePhoto(UUID id, PhotoGalleryItemUpsertRequest request) {
        PhotoGalleryItem item = itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Photo not found: " + id));
        applyItem(item, request);
        return toItemDto(itemRepository.save(item));
    }

    @Transactional
    public void deletePhoto(UUID id) {
        PhotoGalleryItem item = itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Photo not found: " + id));
        itemRepository.delete(item);
    }

    private PhotoCategory findCategoryOrThrow(UUID id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("PhotoCategory not found: " + id));
    }

    private void applyCategory(PhotoCategory category, PhotoCategoryUpsertRequest request) {
        category.setName(request.name());
        category.setNameZh(Objects.requireNonNullElse(request.nameZh(), ""));
        category.setNameZhHans(Objects.requireNonNullElse(request.nameZhHans(), ""));
        category.setDescriptionEn(Objects.requireNonNullElse(request.descriptionEn(), ""));
        category.setDescriptionZh(Objects.requireNonNullElse(request.descriptionZh(), ""));
        category.setDescriptionZhHans(Objects.requireNonNullElse(request.descriptionZhHans(), ""));
        category.setSortOrder(request.sortOrder());
    }

    private void applyItem(PhotoGalleryItem item, PhotoGalleryItemUpsertRequest request) {
        item.setTitle(request.title());
        item.setDescription(Objects.requireNonNullElse(request.description(), ""));
        item.setImageFileName(request.imageFileName());
        item.setExcludeFromGallery(request.excludeFromGallery());
        item.setPhotoDate(request.photoDate());
        item.setPhotoCategory(request.photoCategoryId() != null ? findCategoryOrThrow(request.photoCategoryId()) : null);
    }

    private PhotoCategoryDto toCategoryDto(PhotoCategory category) {
        return new PhotoCategoryDto(
                category.getPhotoCategoryId(),
                category.getName(),
                category.getNameZh(),
                category.getNameZhHans(),
                category.getDescriptionEn(),
                category.getDescriptionZh(),
                category.getDescriptionZhHans(),
                category.getSortOrder());
    }

    private PhotoGalleryItemDto toItemDto(PhotoGalleryItem item) {
        return new PhotoGalleryItemDto(
                item.getId(),
                item.getTitle(),
                item.getDescription(),
                item.getImageFileName(),
                item.isExcludeFromGallery(),
                item.getPhotoDate(),
                item.getPhotoCategory() != null ? item.getPhotoCategory().getPhotoCategoryId() : null,
                item.getCreatedAt());
    }
}
