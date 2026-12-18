package com.gym.exception;

public class PlanNotFoundException extends RuntimeException {

    public PlanNotFoundException(Long id) {
        super("no venue with id " + id);
    }
}
