package com.example.bihin.repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import com.example.bihin.domain.Item;

// 備品の置き場所。メモリ上の Map に入れる（プログラムを終えると消える）
public class ItemRepository {

    private Map<Long, Item> store = new HashMap<>();
    private long nextId = 1;

    // 保存する。初めて保存するものには、ID を付ける
    public Item save(Item item) {
        if (item.getId() == null) {
            item.setId(nextId);
            nextId++;
        }
        store.put(item.getId(), item);
        return item;
    }

    public Optional<Item> findById(Long id) {
        Item item = store.get(id);
        if (item == null) {
            return Optional.empty();
        }
        return Optional.of(item);
    }

}
