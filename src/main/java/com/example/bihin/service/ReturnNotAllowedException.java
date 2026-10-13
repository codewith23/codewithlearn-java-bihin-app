package com.example.bihin.service;

// 借りた本人でも管理者でもない人が返却しようとしたときに投げる
public class ReturnNotAllowedException extends RuntimeException {

    public ReturnNotAllowedException() {
        super("自分が借りた備品だけ返却できます");
    }

}
