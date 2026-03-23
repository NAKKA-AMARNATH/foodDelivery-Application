// common/exception/ResourceNotFoundException.java
package com.amarnath.foodDelivery.foodDelivery.common.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}