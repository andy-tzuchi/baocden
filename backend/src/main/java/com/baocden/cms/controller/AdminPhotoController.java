package com.baocden.cms.controller;

import com.baocden.cms.dto.PhotoDtos.PhotoCategoryDto;
import com.baocden.cms.dto.PhotoDtos.PhotoCategoryUpsertRequest;
import com.baocden.cms.dto.PhotoDtos.PhotoGalleryItemDto;
import com.baocden.cms.dto.PhotoDtos.PhotoGalleryItemUpsertRequest;
import com.baocden.cms.service.PhotoGalleryService;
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
@RequestMapping("/api/admin")
@PreAuthorize("hasAuthority('PERM_PHOTOS')")
public class AdminPhotoController {

    private final PhotoGalleryService service;

    public AdminPhotoController(PhotoGalleryService service) {
        this.service = service;
    }

    @GetMapping("/photo-categories")
    public List<PhotoCategoryDto> getCategories() {
        return service.getAllCategories();
    }

    @PostMapping("/photo-categories")
    @ResponseStatus(HttpStatus.CREATED)
    public PhotoCategoryDto createCategory(@Valid @RequestBody PhotoCategoryUpsertRequest request) {
        return service.createCategory(request);
    }

    @PutMapping("/photo-categories/{id}")
    public PhotoCategoryDto updateCategory(
            @PathVariable UUID id,
            @Valid @RequestBody PhotoCategoryUpsertRequest request) {
        return service.updateCategory(id, request);
    }

    @DeleteMapping("/photo-categories/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCategory(@PathVariable UUID id) {
        service.deleteCategory(id);
    }

    @GetMapping("/gallery")
    public List<PhotoGalleryItemDto> getPhotos() {
        return service.getAllPhotos();
    }

    @PostMapping("/gallery")
    @ResponseStatus(HttpStatus.CREATED)
    public PhotoGalleryItemDto createPhoto(@Valid @RequestBody PhotoGalleryItemUpsertRequest request) {
        return service.createPhoto(request);
    }

    @PutMapping("/gallery/{id}")
    public PhotoGalleryItemDto updatePhoto(
            @PathVariable UUID id,
            @Valid @RequestBody PhotoGalleryItemUpsertRequest request) {
        return service.updatePhoto(id, request);
    }

    @DeleteMapping("/gallery/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePhoto(@PathVariable UUID id) {
        service.deletePhoto(id);
    }
}
