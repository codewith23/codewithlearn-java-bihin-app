package com.example.bihin.domain;

import java.time.LocalDate;

// 貸出の記録。returnedAt が null なら「貸出中」
public class Loan {

    private Long id;
    private Item item;
    private User user;
    private LocalDate loanedAt;
    private LocalDate dueDate;
    private LocalDate returnedAt;

    public Loan(Item item, User user,
            LocalDate loanedAt, LocalDate dueDate) {
        this.item = item;
        this.user = user;
        this.loanedAt = loanedAt;
        this.dueDate = dueDate;
    }

    public boolean isReturned() {
        return returnedAt != null;
    }

    // 延滞は状態として持たず、「今日」との比較で求める
    public boolean isOverdue(LocalDate today) {
        return returnedAt == null
                && dueDate.isBefore(today);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Item getItem() {
        return item;
    }

    public User getUser() {
        return user;
    }

    public LocalDate getLoanedAt() {
        return loanedAt;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnedAt() {
        return returnedAt;
    }

    public void setReturnedAt(LocalDate returnedAt) {
        this.returnedAt = returnedAt;
    }

}
