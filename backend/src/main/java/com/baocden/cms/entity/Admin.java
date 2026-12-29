package com.baocden.cms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "admins")
public class Admin extends BaseAuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "admin_id", nullable = false, updatable = false)
    private UUID adminId;

    @Column(name = "username", nullable = false, unique = true, length = 100)
    private String username;

    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    @Column(name = "can_manage_admins", nullable = false)
    private boolean canManageAdmins;

    @Column(name = "can_manage_email", nullable = false)
    private boolean canManageEmail;

    @Column(name = "can_manage_calendar", nullable = false)
    private boolean canManageCalendar;

    @Column(name = "can_manage_pages", nullable = false)
    private boolean canManagePages;

    @Column(name = "can_manage_content_page_order", nullable = false)
    private boolean canManageContentPageOrder;

    @Column(name = "can_manage_photos", nullable = false)
    private boolean canManagePhotos;

    @Column(name = "can_manage_masters", nullable = false)
    private boolean canManageMasters;

    @Column(name = "can_manage_translations", nullable = false)
    private boolean canManageTranslations;

    @Column(name = "can_manage_permissions", nullable = false)
    private boolean canManagePermissions;

    public List<String> toPermissionList() {
        List<String> permissions = new ArrayList<>();
        if (canManageAdmins) permissions.add("PERM_ADMINS");
        if (canManageEmail) permissions.add("PERM_EMAIL");
        if (canManageCalendar) permissions.add("PERM_CALENDAR");
        if (canManagePages) permissions.add("PERM_PAGES");
        if (canManageContentPageOrder) permissions.add("PERM_CONTENT_PAGE_ORDER");
        if (canManagePhotos) permissions.add("PERM_PHOTOS");
        if (canManageMasters) permissions.add("PERM_MASTERS");
        if (canManageTranslations) permissions.add("PERM_TRANSLATIONS");
        if (canManagePermissions) permissions.add("PERM_PERMISSIONS");
        return permissions;
    }

    public UUID getAdminId() { return adminId; }
    public void setAdminId(UUID adminId) { this.adminId = adminId; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
    public boolean isCanManageAdmins() { return canManageAdmins; }
    public void setCanManageAdmins(boolean canManageAdmins) { this.canManageAdmins = canManageAdmins; }
    public boolean isCanManageEmail() { return canManageEmail; }
    public void setCanManageEmail(boolean canManageEmail) { this.canManageEmail = canManageEmail; }
    public boolean isCanManageCalendar() { return canManageCalendar; }
    public void setCanManageCalendar(boolean canManageCalendar) { this.canManageCalendar = canManageCalendar; }
    public boolean isCanManagePages() { return canManagePages; }
    public void setCanManagePages(boolean canManagePages) { this.canManagePages = canManagePages; }
    public boolean isCanManageContentPageOrder() { return canManageContentPageOrder; }
    public void setCanManageContentPageOrder(boolean canManageContentPageOrder) { this.canManageContentPageOrder = canManageContentPageOrder; }
    public boolean isCanManagePhotos() { return canManagePhotos; }
    public void setCanManagePhotos(boolean canManagePhotos) { this.canManagePhotos = canManagePhotos; }
    public boolean isCanManageMasters() { return canManageMasters; }
    public void setCanManageMasters(boolean canManageMasters) { this.canManageMasters = canManageMasters; }
    public boolean isCanManageTranslations() { return canManageTranslations; }
    public void setCanManageTranslations(boolean canManageTranslations) { this.canManageTranslations = canManageTranslations; }
    public boolean isCanManagePermissions() { return canManagePermissions; }
    public void setCanManagePermissions(boolean canManagePermissions) { this.canManagePermissions = canManagePermissions; }
}
