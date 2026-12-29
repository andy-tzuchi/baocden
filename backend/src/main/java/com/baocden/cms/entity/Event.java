package com.baocden.cms.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "events")
public class Event extends BaseAuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "event_id", nullable = false, updatable = false)
    private UUID eventId;

    @Column(name = "event_name", nullable = false)
    private String eventName;

    @Column(name = "event_name_zh", nullable = false)
    private String eventNameZh = "";

    @Column(name = "event_name_zh_hans", nullable = false)
    private String eventNameZhHans = "";

    @Column(name = "event_description", nullable = false, columnDefinition = "TEXT")
    private String eventDescription = "";

    @Column(name = "event_description_zh", nullable = false, columnDefinition = "TEXT")
    private String eventDescriptionZh = "";

    @Column(name = "event_description_zh_hans", nullable = false, columnDefinition = "TEXT")
    private String eventDescriptionZhHans = "";

    @Column(name = "event_date", nullable = false)
    private Instant eventDate;

    @Column(name = "event_signup_enabled", nullable = false)
    private boolean eventSignupEnabled;

    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<EventSignup> signups = new ArrayList<>();

    public UUID getEventId() { return eventId; }
    public void setEventId(UUID eventId) { this.eventId = eventId; }
    public String getEventName() { return eventName; }
    public void setEventName(String eventName) { this.eventName = eventName; }
    public String getEventNameZh() { return eventNameZh; }
    public void setEventNameZh(String eventNameZh) { this.eventNameZh = eventNameZh; }
    public String getEventNameZhHans() { return eventNameZhHans; }
    public void setEventNameZhHans(String eventNameZhHans) { this.eventNameZhHans = eventNameZhHans; }
    public String getEventDescription() { return eventDescription; }
    public void setEventDescription(String eventDescription) { this.eventDescription = eventDescription; }
    public String getEventDescriptionZh() { return eventDescriptionZh; }
    public void setEventDescriptionZh(String eventDescriptionZh) { this.eventDescriptionZh = eventDescriptionZh; }
    public String getEventDescriptionZhHans() { return eventDescriptionZhHans; }
    public void setEventDescriptionZhHans(String eventDescriptionZhHans) { this.eventDescriptionZhHans = eventDescriptionZhHans; }
    public Instant getEventDate() { return eventDate; }
    public void setEventDate(Instant eventDate) { this.eventDate = eventDate; }
    public boolean isEventSignupEnabled() { return eventSignupEnabled; }
    public void setEventSignupEnabled(boolean eventSignupEnabled) { this.eventSignupEnabled = eventSignupEnabled; }
    public List<EventSignup> getSignups() { return signups; }
    public void setSignups(List<EventSignup> signups) { this.signups = signups; }
}
