package com.example.bihin.repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import com.example.bihin.domain.Loan;

// 貸出の記録の置き場所
public class LoanRepository {

    private Map<Long, Loan> store = new HashMap<>();
    private long nextId = 1;

    public Loan save(Loan loan) {
        if (loan.getId() == null) {
            loan.setId(nextId);
            nextId++;
        }
        store.put(loan.getId(), loan);
        return loan;
    }

    public Optional<Loan> findById(Long id) {
        Loan loan = store.get(id);
        if (loan == null) {
            return Optional.empty();
        }
        return Optional.of(loan);
    }

}
