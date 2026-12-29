package com.baocden.cms.controller;

import com.baocden.cms.dto.AdminUserDtos.AdminUserCreateRequest;
import com.baocden.cms.dto.AdminUserDtos.AdminUserDto;
import com.baocden.cms.dto.AdminUserDtos.AdminUserUpdateRequest;
import com.baocden.cms.service.AdminUserService;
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
@RequestMapping("/api/admin/users")
@PreAuthorize("hasAuthority('PERM_ADMINS') or hasAuthority('PERM_PERMISSIONS')")
public class AdminUserController {

    private final AdminUserService service;

    public AdminUserController(AdminUserService service) {
        this.service = service;
    }

    @GetMapping
    public List<AdminUserDto> getAll() {
        return service.getAllAdmins();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AdminUserDto create(@Valid @RequestBody AdminUserCreateRequest request) {
        return service.createAdmin(request);
    }

    @PutMapping("/{id}")
    public AdminUserDto update(
            @PathVariable UUID id,
            @Valid @RequestBody AdminUserUpdateRequest request) {
        return service.updateAdmin(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        service.deleteAdmin(id);
    }
}
