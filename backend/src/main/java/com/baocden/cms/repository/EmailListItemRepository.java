package com.baocden.cms.repository;

import com.baocden.cms.entity.EmailListItem;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailListItemRepository extends JpaRepository<EmailListItem, Long> {
    Optional<EmailListItem> findByEmailAddressIgnoreCase(String emailAddress);
    boolean existsByEmailAddressIgnoreCase(String emailAddress);
}
