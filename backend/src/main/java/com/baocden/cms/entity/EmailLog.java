package com.baocden.cms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import java.time.Instant;

@Entity
@Table(name = "email_logs")
public class EmailLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "email_log_id")
    private Long emailLogId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "email_record_id", nullable = false)
    private EmailMessage emailMessage;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "email_list_item_id", nullable = false)
    private EmailListItem emailListItem;

    @Column(name = "email_send_date", nullable = false, updatable = false)
    private Instant emailSendDate;

    @PrePersist
    protected void onCreate() {
        this.emailSendDate = Instant.now();
    }

    public Long getEmailLogId() { return emailLogId; }
    public void setEmailLogId(Long emailLogId) { this.emailLogId = emailLogId; }
    public EmailMessage getEmailMessage() { return emailMessage; }
    public void setEmailMessage(EmailMessage emailMessage) { this.emailMessage = emailMessage; }
    public EmailListItem getEmailListItem() { return emailListItem; }
    public void setEmailListItem(EmailListItem emailListItem) { this.emailListItem = emailListItem; }
    public Instant getEmailSendDate() { return emailSendDate; }
    public void setEmailSendDate(Instant emailSendDate) { this.emailSendDate = emailSendDate; }
}
