package com.gym.exception;

public class DuplicateNameException extends RuntimeException {

    public DuplicateNameException(String plan) {
        super("plane name " + plan + " is already used");
    }
}