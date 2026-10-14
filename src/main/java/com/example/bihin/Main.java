package com.example.bihin;

import java.util.List;

import com.example.bihin.domain.Item;
import com.example.bihin.domain.ItemStatus;

public class Main {

    public static void main(String[] args) {
        List<Item> items = List.of(
                new Item("プロジェクター", "映像機器", 48000, ItemStatus.ON_LOAN),
                new Item("デジタルカメラ", "撮影機材", 65000, ItemStatus.ON_LOAN),
                new Item("電動ドライバー", "工具", 12000, ItemStatus.AVAILABLE),
                new Item("三脚", "撮影機材", 8000, ItemStatus.AVAILABLE));

        System.out.println("備品一覧（" + items.size() + "件）");
        for (Item item : items) {
            System.out.println(item + "：" + textOf(item.getStatus()));
        }
    }

    static String textOf(ItemStatus status) {
        return switch (status) {
            case AVAILABLE -> "利用可能";
            case ON_LOAN -> "貸出中";
            case RETIRED -> "廃棄済み";
        };
    }

}
