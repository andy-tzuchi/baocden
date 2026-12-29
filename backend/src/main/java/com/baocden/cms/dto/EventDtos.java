package com.baocden.cms.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.Instant;
import java.util.UUID;

public final class EventDtos {
    private EventDtos() {}

    public record EventDto(
            UUID eventId,
            String eventName,
            String eventNameZh,
            String eventNameZhHans,
            String eventDescription,
            String eventDescriptionZh,
            String eventDescriptionZhHans,
            Instant eventDate,
            boolean eventSignupEnabled,
            Instant createdAt,
            Instant updatedAt) {}

    public record EventUpsertRequest(
            @NotBlank String eventName,
            String eventNameZh,
            String eventNameZhHans,
            String eventDescription,
            String eventDescriptionZh,
            String eventDescriptionZhHans,
            @NotNull Instant eventDate,
            boolean eventSignupEnabled) {}

    public record EventSignupRequest(
            @NotBlank String name,
            @NotBlank @Email String email,
            String offering) {}

    public record EventSignupDto(
            Long eventSignupId,
            UUID eventId,
            String name,
            String email,
            String offering,
            Instant createdAt) {}
}
