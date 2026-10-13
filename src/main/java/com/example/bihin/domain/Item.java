package com.example.bihin.domain;

// 備品
public class Item implements Labeled {

    private Long id;
    private String name;
    private String category;
    private int price;
    private ItemStatus status;

    public Item(String name, String category,
            int price, ItemStatus status) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    // 保存するときに、置き場所（ItemRepository）が番号を付ける
    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public int getPrice() {
        return price;
    }

    public ItemStatus getStatus() {
        return status;
    }

    public void setStatus(ItemStatus status) {
        this.status = status;
    }

    public boolean isOnLoan() {
        return status == ItemStatus.ON_LOAN;
    }

    @Override
    public String label() {
        return name + "（" + category + "）";
    }

    @Override
    public String toString() {
        return name + "（" + category + "）"
                + price + "円";
    }

    // 名前が同じなら、同じ備品とみなす（Java 編の練習用の決め方）
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Item)) {
            return false;
        }
        Item other = (Item) o;
        return name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }

}
