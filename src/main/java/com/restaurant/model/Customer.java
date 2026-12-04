
package com.restaurant.model;

import com.restaurant.exception.InvalidCustomerException;

public class Customer {

    private final String id;
    private final String name;
    private final String email;

    public Customer(String id, String name, String email) {

        if (id == null || id.isBlank()) {
            throw new InvalidCustomerException(
                "Customer ID cannot be empty."
            );
        }

        if (name == null || name.isBlank()) {
            throw new InvalidCustomerException(
                "Customer name cannot be empty."
            );
        }

        if (email == null || !email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new InvalidCustomerException(
                "Invalid customer email."
            );
        }

        this.id = id;
        this.name = name;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}
