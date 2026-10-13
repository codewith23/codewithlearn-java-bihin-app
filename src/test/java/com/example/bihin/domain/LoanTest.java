package com.example.bihin.domain;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

class LoanTest {

    @Test
    void 延滞は期限の翌日からで返却済みなら延滞ではない() {
        // 10/07 に借りて、期限は 10/14
        LocalDate due = LocalDate.of(2026, 10, 14);
        Loan loan = new Loan(null, null, LocalDate.of(2026, 10, 7), due);

        assertFalse(loan.isOverdue(due));
        assertTrue(loan.isOverdue(due.plusDays(1)));

        loan.setReturnedAt(due.plusDays(1));
        assertFalse(loan.isOverdue(due.plusDays(1)));
    }

}
