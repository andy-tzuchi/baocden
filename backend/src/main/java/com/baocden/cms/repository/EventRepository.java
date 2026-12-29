package com.baocden.cms.repository;

import com.baocden.cms.entity.Event;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, UUID> {
    List<Event> findByEventDateGreaterThanEqualOrderByEventDateAsc(Instant now);
    List<Event> findByEventDateLessThanOrderByEventDateDesc(Instant now);
    List<Event> findAllByOrderByEventDateDesc();
}
