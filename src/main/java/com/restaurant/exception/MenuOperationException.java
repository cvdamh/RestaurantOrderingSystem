
package com.restaurant.exception;

public class MenuOperationException extends RestaurantException {

    private static final long serialVersionUID = 1L;

    public MenuOperationException(String message) {
        super(message);
    }

    public MenuOperationException(String message, Throwable cause) {
        super(message, cause);
    }
}
