package com.baocden.cms.service;

import com.baocden.cms.dto.EventDtos.EventDto;
import com.baocden.cms.dto.EventDtos.EventSignupDto;
import com.baocden.cms.dto.EventDtos.EventSignupRequest;
import com.baocden.cms.dto.EventDtos.EventUpsertRequest;
import com.baocden.cms.entity.Event;
import com.baocden.cms.entity.EventSignup;
import com.baocden.cms.exception.BadRequestException;
import com.baocden.cms.exception.ResourceNotFoundException;
import com.baocden.cms.repository.EventRepository;
import com.baocden.cms.repository.EventSignupRepository;
import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EventService {

    private final EventRepository eventRepository;
    private final EventSignupRepository eventSignupRepository;

    public EventService(EventRepository eventRepository, EventSignupRepository eventSignupRepository) {
        this.eventRepository = eventRepository;
        this.eventSignupRepository = eventSignupRepository;
    }

    @Transactional(readOnly = true)
    public List<EventDto> getUpcomingEvents() {
        return eventRepository.findByEventDateGreaterThanEqualOrderByEventDateAsc(Instant.now())
                .stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<EventDto> getPastEvents() {
        return eventRepository.findByEventDateLessThanOrderByEventDateDesc(Instant.now())
                .stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<EventDto> getAllEvents() {
        return eventRepository.findAllByOrderByEventDateDesc()
                .stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public EventDto getEventById(UUID id) {
        return toDto(findOrThrow(id));
    }

    @Transactional
    public EventDto createEvent(EventUpsertRequest request) {
        Event event = new Event();
        applyRequest(event, request);
        return toDto(eventRepository.save(event));
    }

    @Transactional
    public EventDto updateEvent(UUID id, EventUpsertRequest request) {
        Event event = findOrThrow(id);
        applyRequest(event, request);
        return toDto(eventRepository.save(event));
    }

    @Transactional
    public void deleteEvent(UUID id) {
        eventRepository.delete(findOrThrow(id));
    }

    @Transactional
    public EventSignupDto signupForEvent(UUID eventId, EventSignupRequest request) {
        Event event = findOrThrow(eventId);
        if (!event.isEventSignupEnabled()) {
            throw new BadRequestException("Signup is not enabled for this event");
        }
        if (event.getEventDate().isBefore(Instant.now())) {
            throw new BadRequestException("Cannot sign up for a past event");
        }
        EventSignup signup = new EventSignup();
        signup.setEvent(event);
        signup.setName(request.name());
        signup.setEmail(request.email());
        signup.setOffering(Objects.requireNonNullElse(request.offering(), ""));
        return toSignupDto(eventSignupRepository.save(signup));
    }

    @Transactional(readOnly = true)
    public List<EventSignupDto> getSignupsForEvent(UUID eventId) {
        findOrThrow(eventId);
        return eventSignupRepository.findByEventEventIdOrderByCreatedAtDesc(eventId)
                .stream().map(this::toSignupDto).toList();
    }

    private Event findOrThrow(UUID id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found: " + id));
    }

    private void applyRequest(Event event, EventUpsertRequest request) {
        event.setEventName(request.eventName());
        event.setEventNameZh(Objects.requireNonNullElse(request.eventNameZh(), ""));
        event.setEventNameZhHans(Objects.requireNonNullElse(request.eventNameZhHans(), ""));
        event.setEventDescription(Objects.requireNonNullElse(request.eventDescription(), ""));
        event.setEventDescriptionZh(Objects.requireNonNullElse(request.eventDescriptionZh(), ""));
        event.setEventDescriptionZhHans(Objects.requireNonNullElse(request.eventDescriptionZhHans(), ""));
        event.setEventDate(request.eventDate());
        event.setEventSignupEnabled(request.eventSignupEnabled());
    }

    private EventDto toDto(Event event) {
        return new EventDto(
                event.getEventId(),
                event.getEventName(),
                event.getEventNameZh(),
                event.getEventNameZhHans(),
                event.getEventDescription(),
                event.getEventDescriptionZh(),
                event.getEventDescriptionZhHans(),
                event.getEventDate(),
                event.isEventSignupEnabled(),
                event.getCreatedAt(),
                event.getUpdatedAt());
    }

    private EventSignupDto toSignupDto(EventSignup signup) {
        return new EventSignupDto(
                signup.getEventSignupId(),
                signup.getEvent().getEventId(),
                signup.getName(),
                signup.getEmail(),
                signup.getOffering(),
                signup.getCreatedAt());
    }
}
