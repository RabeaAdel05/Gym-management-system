package com.gym.exception;

public class TrainerNotFoundException extends RuntimeException {

    public TrainerNotFoundException(Long id) {
        super("no trainer with id " + id);
    }
}
