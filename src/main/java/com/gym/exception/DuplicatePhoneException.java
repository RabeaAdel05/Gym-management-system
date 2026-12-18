package com.gym.exception;

public class DuplicatePhoneException extends RuntimeException {

    public DuplicatePhoneException(String phone) {
        super("phone number " + phone + " is already used");
    }
}