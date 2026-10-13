package com.example.bihin.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.example.bihin.domain.Item;
import com.example.bihin.domain.ItemStatus;

import org.junit.jupiter.api.Test;

class LoanServiceTest {

    LoanService loanService = new LoanService();

    @Test
    void 利用可能な備品を借りると貸出中になる() {
        // 準備
        Item tripod = new Item("三脚", "撮影機材", 8000, ItemStatus.AVAILABLE);

        // 実行
        loanService.borrow(tripod);

        // 検証
        assertEquals(ItemStatus.ON_LOAN, tripod.getStatus());
    }

    @Test
    void 貸出中の備品は借りられない() {
        Item camera = new Item("デジタルカメラ", "撮影機材", 65000, ItemStatus.ON_LOAN);

        ItemNotAvailableException e = assertThrows(
                ItemNotAvailableException.class,
                () -> loanService.borrow(camera));

        assertEquals("この備品は貸出中のため借りられません", e.getMessage());
    }

    @Test
    void 廃棄済みの備品は借りられない() {
        Item old = new Item("旧型プロジェクター", "映像機器", 30000, ItemStatus.RETIRED);

        ItemNotAvailableException e = assertThrows(
                ItemNotAvailableException.class,
                () -> loanService.borrow(old));

        assertEquals("廃棄済みの備品は借りられません", e.getMessage());
    }

}
