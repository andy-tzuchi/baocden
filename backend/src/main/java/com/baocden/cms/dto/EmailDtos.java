package com.baocden.cms.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public final class EmailDtos {
    private EmailDtos() {}

    public record NewsletterSubscribeRequest(
            String firstName,
            @NotBlank String lastName,
            @NotBlank @Email String email) {}

    public record NewsletterSubscribeResponse(
            boolean subscribed,
            String message) {}
}
