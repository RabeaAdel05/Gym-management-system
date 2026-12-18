package com.gym.exception;

public class DuplicateTitleException extends RuntimeException {

    public DuplicateTitleException(String title) {
        super("an plan with the title '" + title + "' already exists");
    }
}
