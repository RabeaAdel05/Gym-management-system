
package com.gym.exception;

public class ActiveSubscriptionException extends RuntimeException {

    public ActiveSubscriptionException(Long memberId) {
        super("member with id " + memberId +
                " already has an active subscription");
    }
}
