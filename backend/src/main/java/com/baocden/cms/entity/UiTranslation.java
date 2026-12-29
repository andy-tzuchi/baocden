package com.baocden.cms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;

@Entity
@Table(name = "ui_translations")
public class UiTranslation extends BaseAuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "ui_translation_id", nullable = false, updatable = false)
    private UUID uiTranslationId;

    @Column(name = "ui_element_name", nullable = false, unique = true)
    private String uiElementName;

    @Column(name = "english", nullable = false, columnDefinition = "TEXT")
    private String english = "";

    @Column(name = "traditional_chinese", nullable = false, columnDefinition = "TEXT")
    private String traditionalChinese = "";

    @Column(name = "simplified_chinese", nullable = false, columnDefinition = "TEXT")
    private String simplifiedChinese = "";

    public UUID getUiTranslationId() { return uiTranslationId; }
    public void setUiTranslationId(UUID uiTranslationId) { this.uiTranslationId = uiTranslationId; }
    public String getUiElementName() { return uiElementName; }
    public void setUiElementName(String uiElementName) { this.uiElementName = uiElementName; }
    public String getEnglish() { return english; }
    public void setEnglish(String english) { this.english = english; }
    public String getTraditionalChinese() { return traditionalChinese; }
    public void setTraditionalChinese(String traditionalChinese) { this.traditionalChinese = traditionalChinese; }
    public String getSimplifiedChinese() { return simplifiedChinese; }
    public void setSimplifiedChinese(String simplifiedChinese) { this.simplifiedChinese = simplifiedChinese; }
}
