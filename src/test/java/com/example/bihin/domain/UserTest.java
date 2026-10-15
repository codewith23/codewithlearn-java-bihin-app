package com.example.bihin.domain;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class UserTest {

    @Test
    void 備品を管理できるのは管理者だけ() {
        User sato = new User("sato", "佐藤");
        User admin = new AdminUser("admin", "管理者");

        assertFalse(sato.canManageItems());
        assertTrue(admin.canManageItems());
    }

}
