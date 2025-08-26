package com.exam.bank.exception;

public class NotFoundBankAccountException extends RuntimeException {
    public NotFoundBankAccountException(String message) {
        super(message);
    }
}
