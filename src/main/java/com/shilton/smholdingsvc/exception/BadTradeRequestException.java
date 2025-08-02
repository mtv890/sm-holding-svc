package com.shilton.smholdingsvc.exception;

public class BadTradeRequestException extends RuntimeException {
    public BadTradeRequestException(String message) {
        super(message);
    }
}
