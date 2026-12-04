
package com.restaurant.exception;

public class InvalidCustomerException extends RestaurantException {

    private static final long serialVersionUID = 1L;

    public InvalidCustomerException(String message) {
        super(message);
    }

    public InvalidCustomerException(String message, Throwable cause) {
        super(message, cause);
    }
}
