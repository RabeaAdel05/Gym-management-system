package com.gym.exception;

public class TrainerHasMembersException extends RuntimeException {

    public TrainerHasMembersException(Long trainerId) {
        super("Cannot delete trainer with ID " + trainerId
                + " because this trainer has assigned members.");
    }
}