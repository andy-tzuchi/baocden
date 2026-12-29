package com.baocden.cms.controller;

import com.baocden.cms.dto.EventDtos.EventDto;
import com.baocden.cms.dto.EventDtos.EventSignupDto;
import com.baocden.cms.dto.EventDtos.EventUpsertRequest;
import com.baocden.cms.service.EventService;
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
@RequestMapping("/api/admin/events")
@PreAuthorize("hasAuthority('PERM_CALENDAR')")
public class AdminEventController {

    private final EventService service;

    public AdminEventController(EventService service) {
        this.service = service;
    }

    @GetMapping
    public List<EventDto> getAll() {
        return service.getAllEvents();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EventDto create(@Valid @RequestBody EventUpsertRequest request) {
        return service.createEvent(request);
    }

    @PutMapping("/{id}")
    public EventDto update(
            @PathVariable UUID id,
            @Valid @RequestBody EventUpsertRequest request) {
        return service.updateEvent(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        service.deleteEvent(id);
    }

    @GetMapping("/{id}/signups")
    public List<EventSignupDto> getSignups(@PathVariable UUID id) {
        return service.getSignupsForEvent(id);
    }
}
