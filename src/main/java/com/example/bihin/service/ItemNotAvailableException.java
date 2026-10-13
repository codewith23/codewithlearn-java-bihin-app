package com.example.bihin.service;

import com.example.bihin.domain.Item;
import com.example.bihin.domain.ItemStatus;

// 利用可能でない備品を借りようとしたときに投げる
public class ItemNotAvailableException extends RuntimeException {

    public ItemNotAvailableException(Item item) {
        super(messageFor(item));
    }

    private static String messageFor(Item item) {
        if (item.getStatus() == ItemStatus.RETIRED) {
            return "廃棄済みの備品は借りられません";
        }
        return "この備品は貸出中のため借りられません";
    }

}
