package com.baocden.cms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.UUID;

public final class AdminUserDtos {
    private AdminUserDtos() {}

    public record AdminUserDto(
            UUID adminId,
            String username,
            boolean canManageAdmins,
            boolean canManageEmail,
            boolean canManageCalendar,
            boolean canManagePages,
            boolean canManageContentPageOrder,
            boolean canManagePhotos,
            boolean canManageMasters,
            boolean canManageTranslations,
            boolean canManagePermissions) {}

    public record AdminUserCreateRequest(
            @NotBlank @Size(min = 3, max = 100) String username,
            @NotBlank @Size(min = 8, max = 100) String password,
            boolean canManageAdmins,
            boolean canManageEmail,
            boolean canManageCalendar,
            boolean canManagePages,
            boolean canManageContentPageOrder,
            boolean canManagePhotos,
            boolean canManageMasters,
            boolean canManageTranslations,
            boolean canManagePermissions) {}

    public record AdminUserUpdateRequest(
            String password,
            boolean canManageAdmins,
            boolean canManageEmail,
            boolean canManageCalendar,
            boolean canManagePages,
            boolean canManageContentPageOrder,
            boolean canManagePhotos,
            boolean canManageMasters,
            boolean canManageTranslations,
            boolean canManagePermissions) {}
}
