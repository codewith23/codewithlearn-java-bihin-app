package com.example.bihin.service;

import com.example.bihin.domain.Item;
import com.example.bihin.domain.ItemStatus;

// 貸出。備品の状態の変化はここで守る
public class LoanService {

    // 借りる: 状態を確かめてから変える
    public void borrow(Item item) {
        if (item.getStatus() != ItemStatus.AVAILABLE) {
            throw new ItemNotAvailableException(item);
        }
        item.setStatus(ItemStatus.ON_LOAN);
    }

}
