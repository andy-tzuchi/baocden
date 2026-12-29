package com.baocden.cms.dto;

import jakarta.validation.constraints.NotBlank;
import java.util.List;
import java.util.UUID;

public final class AuthDtos {
    private AuthDtos() {}

    public record LoginRequest(
            @NotBlank String username,
            @NotBlank String password) {}

    public record AdminProfileDto(
            UUID adminId,
            String username,
            List<String> permissions) {}

    public record LoginResponse(
            String token,
            AdminProfileDto admin) {}
}
