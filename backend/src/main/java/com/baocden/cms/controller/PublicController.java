package com.baocden.cms.controller;

import com.baocden.cms.dto.ContentPageDtos.ContentPageDetailDto;
import com.baocden.cms.dto.ContentPageDtos.ContentPageSummaryDto;
import com.baocden.cms.dto.EmailDtos.NewsletterSubscribeRequest;
import com.baocden.cms.dto.EmailDtos.NewsletterSubscribeResponse;
import com.baocden.cms.dto.EventDtos.EventDto;
import com.baocden.cms.dto.EventDtos.EventSignupDto;
import com.baocden.cms.dto.EventDtos.EventSignupRequest;
import com.baocden.cms.dto.PhotoDtos.PhotoCategoryDto;
import com.baocden.cms.dto.PhotoDtos.PhotoGalleryItemDto;
import com.baocden.cms.service.ContentPageService;
import com.baocden.cms.service.EventService;
import com.baocden.cms.service.NewsletterService;
import com.baocden.cms.service.PhotoGalleryService;
import com.baocden.cms.service.UiTranslationService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/public")
public class PublicController {

    private final ContentPageService contentPageService;
    private final EventService eventService;
    private final PhotoGalleryService photoGalleryService;
    private final UiTranslationService uiTranslationService;
    private final NewsletterService newsletterService;

    public PublicController(
            ContentPageService contentPageService,
            EventService eventService,
            PhotoGalleryService photoGalleryService,
            UiTranslationService uiTranslationService,
            NewsletterService newsletterService) {
        this.contentPageService = contentPageService;
        this.eventService = eventService;
        this.photoGalleryService = photoGalleryService;
        this.uiTranslationService = uiTranslationService;
        this.newsletterService = newsletterService;
    }

    @GetMapping("/pages/menu")
    public List<ContentPageSummaryDto> getMenu() {
        return contentPageService.getPublicMenuTree();
    }

    @GetMapping("/pages/home")
    public ContentPageDetailDto getHomePage() {
        return contentPageService.getHomePage();
    }

    @GetMapping("/pages/{id}")
    public ContentPageDetailDto getPage(@PathVariable UUID id) {
        return contentPageService.getPageById(id);
    }

    @GetMapping("/events/upcoming")
    public List<EventDto> getUpcomingEvents() {
        return eventService.getUpcomingEvents();
    }

    @GetMapping("/events/past")
    public List<EventDto> getPastEvents() {
        return eventService.getPastEvents();
    }

    @GetMapping("/events/{id}")
    public EventDto getEvent(@PathVariable UUID id) {
        return eventService.getEventById(id);
    }

    @PostMapping("/events/{id}/signup")
    @ResponseStatus(HttpStatus.CREATED)
    public EventSignupDto signupForEvent(
            @PathVariable UUID id,
            @Valid @RequestBody EventSignupRequest request) {
        return eventService.signupForEvent(id, request);
    }

    @GetMapping("/photo-categories")
    public List<PhotoCategoryDto> getPhotoCategories() {
        return photoGalleryService.getAllCategories();
    }

    @GetMapping("/gallery")
    public List<PhotoGalleryItemDto> getGallery(@RequestParam(required = false) UUID categoryId) {
        return photoGalleryService.getPublicPhotos(categoryId);
    }

    @GetMapping("/translations")
    public Map<String, String> getTranslations(@RequestParam(defaultValue = "en") String lang) {
        return uiTranslationService.getTranslationMap(lang);
    }

    @PostMapping("/newsletter/subscribe")
    @ResponseStatus(HttpStatus.CREATED)
    public NewsletterSubscribeResponse subscribeNewsletter(@Valid @RequestBody NewsletterSubscribeRequest request) {
        return newsletterService.subscribe(request);
    }
}
