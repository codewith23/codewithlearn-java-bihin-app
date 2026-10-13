package com.example.bihin.service;

import com.example.bihin.domain.Loan;

// 返却済みの貸出をもう一度返却しようとしたときに投げる
public class LoanAlreadyReturnedException extends RuntimeException {

    public LoanAlreadyReturnedException(Loan loan) {
        super("この貸出はすでに返却されています");
    }

}
