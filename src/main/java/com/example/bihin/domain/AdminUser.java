package com.example.bihin.domain;

// 管理者。備品を管理できる
public class AdminUser extends User {

    public AdminUser(String username,
            String displayName) {
        super(username, displayName);
    }

    @Override
    public boolean canManageItems() {
        return true;
    }

}
