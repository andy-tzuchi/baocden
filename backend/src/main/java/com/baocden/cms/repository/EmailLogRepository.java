package com.baocden.cms.repository;

import com.baocden.cms.entity.EmailLog;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailLogRepository extends JpaRepository<EmailLog, Long> {
    List<EmailLog> findAllByOrderByEmailSendDateDesc();
}
