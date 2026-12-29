package com.baocden.cms.security;

import com.baocden.cms.entity.Admin;
import com.baocden.cms.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminSeedRunner implements CommandLineRunner {

    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;
    private final boolean seedEnabled;
    private final String adminUsername;
    private final String adminPassword;

    public AdminSeedRunner(
            AdminRepository adminRepository,
            PasswordEncoder passwordEncoder,
            @Value("${app.seed.enabled:true}") boolean seedEnabled,
            @Value("${app.seed.admin-username:admin}") String adminUsername,
            @Value("${app.seed.admin-password:ChangeMe123!}") String adminPassword) {
        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
        this.seedEnabled = seedEnabled;
        this.adminUsername = adminUsername;
        this.adminPassword = adminPassword;
    }

    @Override
    public void run(String... args) {
        if (!seedEnabled || adminRepository.count() > 0) {
            return;
        }
        Admin superAdmin = new Admin();
        superAdmin.setUsername(adminUsername);
        superAdmin.setPasswordHash(passwordEncoder.encode(adminPassword));
        superAdmin.setCanManageAdmins(true);
        superAdmin.setCanManageEmail(true);
        superAdmin.setCanManageCalendar(true);
        superAdmin.setCanManagePages(true);
        superAdmin.setCanManageContentPageOrder(true);
        superAdmin.setCanManagePhotos(true);
        superAdmin.setCanManageMasters(true);
        superAdmin.setCanManageTranslations(true);
        superAdmin.setCanManagePermissions(true);
        adminRepository.save(superAdmin);
    }
}
