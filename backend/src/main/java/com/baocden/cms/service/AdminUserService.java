package com.baocden.cms.service;

import com.baocden.cms.dto.AdminUserDtos.AdminUserCreateRequest;
import com.baocden.cms.dto.AdminUserDtos.AdminUserDto;
import com.baocden.cms.dto.AdminUserDtos.AdminUserUpdateRequest;
import com.baocden.cms.entity.Admin;
import com.baocden.cms.exception.BadRequestException;
import com.baocden.cms.exception.ResourceNotFoundException;
import com.baocden.cms.repository.AdminRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AdminUserService {

    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminUserService(AdminRepository adminRepository, PasswordEncoder passwordEncoder) {
        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional(readOnly = true)
    public List<AdminUserDto> getAllAdmins() {
        return adminRepository.findAll().stream().map(this::toDto).toList();
    }

    @Transactional
    public AdminUserDto createAdmin(AdminUserCreateRequest request) {
        if (adminRepository.existsByUsername(request.username())) {
            throw new BadRequestException("Username already exists: " + request.username());
        }
        Admin admin = new Admin();
        admin.setUsername(request.username());
        admin.setPasswordHash(passwordEncoder.encode(request.password()));
        admin.setCanManageAdmins(request.canManageAdmins());
        admin.setCanManageEmail(request.canManageEmail());
        admin.setCanManageCalendar(request.canManageCalendar());
        admin.setCanManagePages(request.canManagePages());
        admin.setCanManageContentPageOrder(request.canManageContentPageOrder());
        admin.setCanManagePhotos(request.canManagePhotos());
        admin.setCanManageMasters(request.canManageMasters());
        admin.setCanManageTranslations(request.canManageTranslations());
        admin.setCanManagePermissions(request.canManagePermissions());
        return toDto(adminRepository.save(admin));
    }

    @Transactional
    public AdminUserDto updateAdmin(UUID id, AdminUserUpdateRequest request) {
        Admin admin = adminRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Admin not found: " + id));
        if (request.password() != null && !request.password().isBlank()) {
            admin.setPasswordHash(passwordEncoder.encode(request.password()));
        }
        admin.setCanManageAdmins(request.canManageAdmins());
        admin.setCanManageEmail(request.canManageEmail());
        admin.setCanManageCalendar(request.canManageCalendar());
        admin.setCanManagePages(request.canManagePages());
        admin.setCanManageContentPageOrder(request.canManageContentPageOrder());
        admin.setCanManagePhotos(request.canManagePhotos());
        admin.setCanManageMasters(request.canManageMasters());
        admin.setCanManageTranslations(request.canManageTranslations());
        admin.setCanManagePermissions(request.canManagePermissions());
        return toDto(adminRepository.save(admin));
    }

    @Transactional
    public void deleteAdmin(UUID id) {
        Admin admin = adminRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Admin not found: " + id));
        adminRepository.delete(admin);
    }

    private AdminUserDto toDto(Admin admin) {
        return new AdminUserDto(
                admin.getAdminId(),
                admin.getUsername(),
                admin.isCanManageAdmins(),
                admin.isCanManageEmail(),
                admin.isCanManageCalendar(),
                admin.isCanManagePages(),
                admin.isCanManageContentPageOrder(),
                admin.isCanManagePhotos(),
                admin.isCanManageMasters(),
                admin.isCanManageTranslations(),
                admin.isCanManagePermissions());
    }
}
