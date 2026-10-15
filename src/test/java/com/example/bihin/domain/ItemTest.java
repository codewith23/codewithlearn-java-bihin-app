package com.example.bihin.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ItemTest {

    @Test
    void 文字列にすると名前とカテゴリと価格が並ぶ() {
        // 準備
        Item tripod = new Item("三脚", "撮影機材", 8000, ItemStatus.AVAILABLE);

        // 実行
        String text = tripod.toString();

        // 検証
        assertEquals("三脚（撮影機材）8000円", text);
    }

    @Test
    void ラベルは名前とカテゴリ() {
        Item tripod = new Item("三脚", "撮影機材", 8000, ItemStatus.AVAILABLE);

        String label = tripod.label();

        assertEquals("三脚（撮影機材）", label);
    }

    @Test
    void 貸出中かどうかは状態で決まる() {
        Item camera = new Item("デジタルカメラ", "撮影機材", 65000, ItemStatus.ON_LOAN);
        Item tripod = new Item("三脚", "撮影機材", 8000, ItemStatus.AVAILABLE);

        assertTrue(camera.isOnLoan());
        assertFalse(tripod.isOnLoan());
    }

    @Test
    void 名前が同じなら同じ備品とみなす() {
        Item a = new Item("三脚", "撮影機材", 8000, ItemStatus.AVAILABLE);
        Item b = new Item("三脚", "撮影機材", 8000, ItemStatus.ON_LOAN);

        assertEquals(a, b);
    }

}
