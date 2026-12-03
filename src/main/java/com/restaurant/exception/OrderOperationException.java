
package com.restaurant.exception;

public class OrderOperationException extends RestaurantException {

    private static final long serialVersionUID = 1L;

    public OrderOperationException(String message) {
        super(message);
    }

    public OrderOperationException(String message, Throwable cause) {
        super(message, cause);
    }
}
