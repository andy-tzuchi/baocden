package com.baocden.cms.repository;

import com.baocden.cms.entity.EventSignup;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventSignupRepository extends JpaRepository<EventSignup, Long> {
    List<EventSignup> findByEventEventIdOrderByCreatedAtDesc(UUID eventId);
}
