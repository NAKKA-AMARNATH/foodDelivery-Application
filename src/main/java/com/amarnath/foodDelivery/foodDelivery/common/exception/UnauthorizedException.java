// common/exception/UnauthorizedException.java
package com.amarnath.foodDelivery.foodDelivery.common.exception;

public class UnauthorizedException extends RuntimeException {
    public UnauthorizedException(String message) {
        super(message);
    }
}