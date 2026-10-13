package com.example.bihin.repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import com.example.bihin.domain.User;

// 利用者の置き場所
public class UserRepository {

    private Map<Long, User> store = new HashMap<>();
    private long nextId = 1;

    public User save(User user) {
        if (user.getId() == null) {
            user.setId(nextId);
            nextId++;
        }
        store.put(user.getId(), user);
        return user;
    }

    public Optional<User> findById(Long id) {
        User user = store.get(id);
        if (user == null) {
            return Optional.empty();
        }
        return Optional.of(user);
    }

}
