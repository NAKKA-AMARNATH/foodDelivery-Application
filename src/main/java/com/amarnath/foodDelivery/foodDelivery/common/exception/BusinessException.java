// common/exception/BusinessException.java
package com.amarnath.foodDelivery.foodDelivery.common.exception;

public class BusinessException extends RuntimeException {
    public BusinessException(String message) {
        super(message);
    }
}