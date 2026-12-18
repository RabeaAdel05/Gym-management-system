
package com.gym.exception;

public class TrainerCapacityException extends RuntimeException {

    public TrainerCapacityException(Long trainerId) {
        super("trainer with id " + trainerId +
                " has reached the maximum capacity of 10 members");
    }
}
