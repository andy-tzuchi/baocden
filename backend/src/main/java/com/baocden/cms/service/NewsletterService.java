package com.baocden.cms.service;

import com.baocden.cms.dto.EmailDtos.NewsletterSubscribeRequest;
import com.baocden.cms.dto.EmailDtos.NewsletterSubscribeResponse;
import com.baocden.cms.entity.EmailListItem;
import com.baocden.cms.repository.EmailListItemRepository;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class NewsletterService {

    private final EmailListItemRepository repository;

    public NewsletterService(EmailListItemRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public NewsletterSubscribeResponse subscribe(NewsletterSubscribeRequest request) {
        String normalizedEmail = request.email().trim().toLowerCase();
        if (repository.existsByEmailAddressIgnoreCase(normalizedEmail)) {
            return new NewsletterSubscribeResponse(true, "You are already subscribed.");
        }
        EmailListItem item = new EmailListItem();
        item.setEmailAddress(normalizedEmail);
        item.setFirstName(Objects.requireNonNullElse(request.firstName(), "").trim());
        item.setLastName(request.lastName().trim());
        repository.save(item);
        return new NewsletterSubscribeResponse(true, "Thank you for subscribing!");
    }
}
