package com.abhibus.exception;

public class UserExist extends RuntimeException {
    public UserExist(String message) {
        super(message);
    }
}
