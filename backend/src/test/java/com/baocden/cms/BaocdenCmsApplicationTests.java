package com.baocden.cms;

import static org.junit.jupiter.api.Assertions.assertFalse;

import com.baocden.cms.service.ContentPageService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
class BaocdenCmsApplicationTests {

    @Autowired
    private ContentPageService contentPageService;

    @Test
    void contextLoads() {
    }

    @Test
    void publicMenuTreeBuildsWithoutCycle() {
        var menu = contentPageService.getPublicMenuTree();
        assertFalse(menu.isEmpty());
    }
}
