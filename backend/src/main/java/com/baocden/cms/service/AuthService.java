package com.baocden.cms.service;

import com.baocden.cms.dto.AuthDtos.AdminProfileDto;
import com.baocden.cms.dto.AuthDtos.LoginRequest;
import com.baocden.cms.dto.AuthDtos.LoginResponse;
import com.baocden.cms.entity.Admin;
import com.baocden.cms.exception.ResourceNotFoundException;
import com.baocden.cms.repository.AdminRepository;
import com.baocden.cms.security.JwtService;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
            AdminRepository adminRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {
        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Transactional(readOnly = true)
    public LoginResponse login(LoginRequest request) {
        Admin admin = adminRepository.findByUsername(request.username())
                .orElseThrow(() -> new BadCredentialsException("Invalid credentials"));

        if (!passwordEncoder.matches(request.password(), admin.getPasswordHash())) {
            throw new BadCredentialsException("Invalid credentials");
        }

        String token = jwtService.generateToken(admin);
        return new LoginResponse(token, toProfile(admin));
    }

    @Transactional(readOnly = true)
    public AdminProfileDto getProfile(String username) {
        Admin admin = adminRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Admin not found: " + username));
        return toProfile(admin);
    }

    private AdminProfileDto toProfile(Admin admin) {
        return new AdminProfileDto(admin.getAdminId(), admin.getUsername(), admin.toPermissionList());
    }
}
