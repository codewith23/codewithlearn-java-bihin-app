package com.example.bihin.domain;

// 利用者
public class User implements Labeled {

    private Long id;
    private String username;
    private String displayName;

    public User(String username, String displayName) {
        this.username = username;
        this.displayName = displayName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public String getDisplayName() {
        return displayName;
    }

    public boolean canManageItems() {
        return false;
    }

    @Override
    public String label() {
        return displayName;
    }

    @Override
    public String toString() {
        return username + "（" + displayName + "）";
    }

}
