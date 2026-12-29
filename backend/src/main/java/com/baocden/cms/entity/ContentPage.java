package com.baocden.cms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "content_pages")
public class ContentPage extends BaseAuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "content_page_id", nullable = false, updatable = false)
    private UUID contentPageId;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "name_zh", nullable = false)
    private String nameZh = "";

    @Column(name = "name_zh_hans", nullable = false)
    private String nameZhHans = "";

    @Column(name = "content_en", nullable = false, columnDefinition = "TEXT")
    private String contentEn = "";

    @Column(name = "content_zh", nullable = false, columnDefinition = "TEXT")
    private String contentZh = "";

    @Column(name = "content_zh_hans", nullable = false, columnDefinition = "TEXT")
    private String contentZhHans = "";

    @Column(name = "exclude_from_menu", nullable = false)
    private boolean excludeFromMenu;

    @Column(name = "sort_order", nullable = false)
    private int sortOrder;

    @Column(name = "page_type", nullable = false)
    private int pageType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private ContentPage parent;

    @OneToMany(mappedBy = "parent", fetch = FetchType.LAZY)
    @OrderBy("sortOrder ASC")
    private List<ContentPage> children = new ArrayList<>();

    public UUID getContentPageId() { return contentPageId; }
    public void setContentPageId(UUID contentPageId) { this.contentPageId = contentPageId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getNameZh() { return nameZh; }
    public void setNameZh(String nameZh) { this.nameZh = nameZh; }
    public String getNameZhHans() { return nameZhHans; }
    public void setNameZhHans(String nameZhHans) { this.nameZhHans = nameZhHans; }
    public String getContentEn() { return contentEn; }
    public void setContentEn(String contentEn) { this.contentEn = contentEn; }
    public String getContentZh() { return contentZh; }
    public void setContentZh(String contentZh) { this.contentZh = contentZh; }
    public String getContentZhHans() { return contentZhHans; }
    public void setContentZhHans(String contentZhHans) { this.contentZhHans = contentZhHans; }
    public boolean isExcludeFromMenu() { return excludeFromMenu; }
    public void setExcludeFromMenu(boolean excludeFromMenu) { this.excludeFromMenu = excludeFromMenu; }
    public int getSortOrder() { return sortOrder; }
    public void setSortOrder(int sortOrder) { this.sortOrder = sortOrder; }
    public int getPageType() { return pageType; }
    public void setPageType(int pageType) { this.pageType = pageType; }
    public ContentPage getParent() { return parent; }
    public void setParent(ContentPage parent) { this.parent = parent; }
    public List<ContentPage> getChildren() { return children; }
    public void setChildren(List<ContentPage> children) { this.children = children; }
}
